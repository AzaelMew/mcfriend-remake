#!/usr/bin/env python3
"""Build a Yarn-named -> Mojang-named mapping table for MC 1.21.1.

Sources:
  * Fabric Yarn v2 tiny (namespaces: official(obf), intermediary, named(yarn))
  * Mojang official client/server mappings (obf -> Mojang names)
The join key is the obfuscated class + member name + descriptor.
"""
import json
import re
import os
import sys
import urllib.request
import zipfile

HERE = os.path.dirname(os.path.abspath(__file__))
OUT = os.path.join(HERE, "mappings")
os.makedirs(OUT, exist_ok=True)

YARN_URL = "https://maven.fabricmc.net/net/fabricmc/yarn/1.21.1+build.3/yarn-1.21.1+build.3.jar"
MOJANG_URLS = [
    "https://piston-data.mojang.com/v1/objects/2244b6f072256667bcd9a73df124d6c58de77992/client.txt",
    "https://piston-data.mojang.com/v1/objects/03f8985492bda0afc0898465341eb0acef35f570/server.txt",
]

def fetch(url, path):
    if not os.path.exists(path):
        print("fetching", url, file=sys.stderr)
        with urllib.request.urlopen(url, timeout=120) as r, open(path, "wb") as f:
            f.write(r.read())
    return path

yarn_jar = fetch(YARN_URL, os.path.join(OUT, "yarn.tiny.jar"))
with zipfile.ZipFile(yarn_jar) as z:
    tiny = z.read("mappings/mappings.tiny").decode("utf-8")

# --- Yarn tiny: FIELD/METHOD <owner> <obfDesc> <obfName> <intermediaryName> <yarnName> ---
yarn_classes, obf_classes, yarn_members = {}, {}, {}
for ln in tiny.splitlines()[1:]:
    p = ln.split("\t")
    if p[0] == "CLASS":
        obf, intermediary, yarn = p[1], p[2], p[3]
        yarn_classes[yarn] = obf
        obf_classes[obf] = yarn
    elif p[0] in ("FIELD", "METHOD"):
        owner, desc, obf_name, _inter, yarn_name = p[1], p[2], p[3], p[4], p[5]
        yarn_members[(owner, p[0], desc, obf_name)] = yarn_name

# --- Mojang mappings -----------------------------------------------------
member_re = re.compile(r"^\s*(?:(?P<start>\d+):(?P<end>\d+):)?(?P<ret>[\w$.\[\]]+)\s+(?P<name>[\w$]+)\s*\((?P<args>[^)]*)\)\s*->\s*(?P<obf>[\w$]+)\s*$")
field_re = re.compile(r"^\s*(?P<type>[\w$.\[\]]+)\s+(?P<name>[\w$]+)\s*->\s*(?P<obf>[\w$]+)\s*$")
class_re = re.compile(r"^(?P<mojang>[\w$.$]+)\s*->\s*(?P<obf>[\w$]+):\s*$")
PRIMS = {"void": "V", "boolean": "Z", "byte": "B", "char": "C", "short": "S", "int": "I", "long": "J", "float": "F", "double": "D"}

mojang_texts = []
for url in MOJANG_URLS:
    txt_path = fetch(url, os.path.join(OUT, os.path.basename(url)))
    with open(txt_path, encoding="utf-8") as f:
        mojang_texts.append(f.readlines())

mojang_classes, obf_from_mojang = {}, {}
for lines in mojang_texts:
    for raw in lines:
        m = class_re.match(raw)
        if m:
            mojang_classes[m.group("obf")] = m.group("mojang")
            obf_from_mojang[m.group("mojang")] = m.group("obf")

def to_obf_type(t):
    t = t.strip()
    arr = ""
    while t.endswith("[]"):
        arr += "["
        t = t[:-2]
    if arr:
        return arr + to_obf_type(t)
    if t in PRIMS:
        return PRIMS[t]
    return "L" + obf_from_mojang.get(t, t).replace(".", "/") + ";"

mojang_members = {}
for lines in mojang_texts:
    current = None
    for raw in lines:
        m = class_re.match(raw)
        if m:
            current = m.group("obf")
            continue
        if current is None:
            continue
        m = member_re.match(raw)
        if m:
            args = [a for a in m.group("args").split(",") if a.strip()]
            desc = "(" + "".join(to_obf_type(a) for a in args) + ")" + to_obf_type(m.group("ret"))
            mojang_members[(current, "METHOD", desc, m.group("obf"))] = m.group("name")
            continue
        m = field_re.match(raw)
        if m:
            key = (current, "FIELD", to_obf_type(m.group("type")), m.group("obf"))
            mojang_members[key] = m.group("name")

# --- Join -----------------------------------------------------------------
classes = {}
for yarn, obf in yarn_classes.items():
    if obf in mojang_classes:
        classes[yarn] = mojang_classes[obf]

member_pairs, per_class = {}, {}
stats = {}
for key, yarn_name in yarn_members.items():
    moj_name = mojang_members.get(key)
    if moj_name is None:
        continue
    obf_cls, kind, desc, obf_name = key
    yarn_cls = obf_classes.get(obf_cls)
    if yarn_cls is None:
        continue
    if kind == "FIELD" and moj_name.startswith("$"):
        continue
    stats[(kind, yarn_name)] = stats.get((kind, yarn_name), set()) | {moj_name}
    member_pairs.setdefault((kind, yarn_name), {}).setdefault(moj_name, 0)
    member_pairs[(kind, yarn_name)][moj_name] += 1
    per_class.setdefault(yarn_cls, {}).setdefault(kind, {})[yarn_name + "||" + desc] = moj_name

global_methods = {}
global_fields = {}
for (kind, name), names in member_pairs.items():
    if len(names) == 1:
        target = next(iter(names))
        (global_methods if kind == "METHOD" else global_fields)[name] = target

out = {"classes": classes, "global_methods": global_methods,
       "global_fields": global_fields, "per_class": per_class}
with open(os.path.join(OUT, "yarn2mojang.json"), "w", encoding="utf-8") as f:
    json.dump(out, f, ensure_ascii=False, separators=(",", ":"))

print(f"classes: {len(classes)} / {len(yarn_classes)}")
print(f"global methods: {len(global_methods)} (ambiguous: {sum(1 for k,v in stats.items() if k[0]=='METHOD' and len(v)>1)})")
print(f"global fields: {len(global_fields)} (ambiguous: {sum(1 for k,v in stats.items() if k[0]=='FIELD' and len(v)>1)})")
print(f"per-class entries: {len(per_class)}")
