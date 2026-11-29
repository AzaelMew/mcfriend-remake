#!/usr/bin/env python3
"""Read Gradle failure output, download failed artifact URLs via curl and install
them into Gradle's module cache. Workaround for intermittent TLS handshakes
between Gradle's HTTP client and maven.neoforged.net."""
import hashlib
import os
import re
import subprocess
import sys
from pathlib import Path

CACHE = Path.home() / ".gradle/caches/modules-2/files-2.1"
text = sys.stdin.read()
urls = set(re.findall(r"https?://[^\s'\"]+", text))
count = 0
for url in urls:
    if not re.search(r"/[^/]+/[^/]+/[^/]+/[^/]+\.(jar|pom|module|zip|txt)$", url):
        continue
    path = url.split("://", 1)[1].split("/", 1)[1]
    # strip leading repo prefix like 'releases/'
    if path.startswith("releases/"):
        path = path[len("releases/"):]
    parts = path.split("/")
    if len(parts) < 4:
        continue
    filename = parts[-1]
    version = parts[-2]
    artifact = parts[-3]
    group = ".".join(parts[:-3])
    tmp = Path("/tmp") / ("prefetch-" + filename)
    r = subprocess.run(["curl", "-fsSL", "--max-time", "600", "-o", str(tmp), url])
    if r.returncode != 0:
        print("FAILED download", url)
        continue
    sha = hashlib.sha1(tmp.read_bytes()).hexdigest()
    dest = CACHE / group / artifact / version / sha
    dest.mkdir(parents=True, exist_ok=True)
    (dest / filename).write_bytes(tmp.read_bytes())
    print("installed", filename, "->", dest)
    count += 1
print("total", count)
