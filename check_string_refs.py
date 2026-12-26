#!/usr/bin/env python3
"""Checks every R.string.xxx used in Kotlin against the names declared in res/values*/strings*.xml.
A name that no language declares is a compile error waiting to happen; this finds it before CI.
Run from the repo root:  python3 check_string_refs.py"""
import os, re, sys, glob
import xml.etree.ElementTree as ET
R = 'Android/app/src/main/res/'
K = 'Android/app/src/main/kotlin/'
if not os.path.isdir(R) or not os.path.isdir(K):
    print('FAIL: run me from the repo root'); sys.exit(1)
declared = set()
for f in glob.glob(R + 'values*/strings*.xml'):
    try:
        for el in ET.parse(f).getroot():
            if isinstance(el.tag, str) and el.tag.endswith('string') and el.get('name'):
                declared.add(el.get('name'))
    except ET.ParseError as e:
        print('FAIL: %s is not valid XML (%s)' % (f, e)); sys.exit(1)
used = {}
for f in glob.glob(K + '**/*.kt', recursive=True):
    s = open(f, encoding='utf-8').read()
    for m in re.finditer(r'(?<!android\.)R\.string\.([A-Za-z_][A-Za-z0-9_]*)', s):
        used.setdefault(m.group(1), set()).add(f.replace(K, ''))
missing = {n: fs for n, fs in used.items() if n not in declared}
for n in sorted(missing):
    print('FAIL: R.string.%s is used but not declared (%s)' % (n, ', '.join(sorted(missing[n]))))
print('string refs OK (%d names used, %d declared)' % (len(used), len(declared)) if not missing else '%d missing' % len(missing))
sys.exit(1 if missing else 0)
