#!/usr/bin/env python3
"""Run the FG dev server with an ASCII-only classpath.

Forge 1.21.1's ClasspathLocator passes classpath URIs to Path.of() without
percent-encoding. The project lives under a path with Cyrillic characters, so
the launcher crashes with "Bad escape". This helper replaces the project path
in the Gradle-generated java command with an ASCII symlink path.
"""
import os
import re
import shlex
import subprocess
import sys

ROOT = os.path.abspath(os.path.join(os.path.dirname(__file__), ".."))
LINK = "/tmp/opencode/mcfriend-forge-ascii"
os.makedirs(os.path.dirname(LINK), exist_ok=True)
if not os.path.lexists(LINK):
    os.symlink(ROOT, LINK)

log = sys.argv[1] if len(sys.argv) > 1 else "/tmp/forge-server-info.log"
text = open(log, encoding="utf-8", errors="replace").read()
match = None
for line in text.splitlines():
    if "Command:" in line and "net.minecraftforge.launcher.Main" in line:
        match = line
if not match:
    raise SystemExit("java command not found in log")

cmd = match.split("Command:", 1)[1].strip()
parts = shlex.split(cmd)
java = parts[0]
args = parts[1:]
args = [a.replace(ROOT, LINK) for a in args]
cp_index = args.index("-cp")
args[cp_index + 1] = args[cp_index + 1].replace(ROOT, LINK)
os.chdir(LINK + "/run")
print("Running Forge server with ASCII classpath", flush=True)
subprocess.run([java] + args)
