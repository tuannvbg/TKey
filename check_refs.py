#!/usr/bin/env python3
"""Cheap pre-push check: every Obj.member used in the Kotlin sources must exist in that object's file."""
import re, os, sys
root = 'Android/app/src'
files = []
for d, _, fs in os.walk(root):
    for f in fs:
        if f.endswith('.kt'): files.append(os.path.join(d, f))
src = {f: open(f, encoding='utf-8', errors='ignore').read() for f in files}
objs = {}
for f, t in src.items():
    for m in re.finditer(r'^(?:\s*)(?:private |internal |public )?object (\w+)', t, re.M):
        objs.setdefault(m.group(1), []).append(f)
bad = []
for f, t in src.items():
    for m in re.finditer(r'\b([A-Z]\w+)\.([a-zA-Z_]\w*)', t):
        o, name = m.group(1), m.group(2)
        if o not in objs or name in ('swift','txt','kt','json','tsv','md','xml','py','kts','bin'): continue
        found = False
        for of in objs[o]:
            ot = src[of]
            if re.search(r'\b(fun|val|var|class|object|interface)\s+(?:<[^>]*>\s*)?(?:\w+\.)?' + re.escape(name) + r'\b', ot) or re.search(r'\b' + re.escape(name) + r'\b\s*(?:\(|,|=|\)|$)', ot[ot.find('object ' + o):] if False else ''): found = True
            if found: break
        if not found and name[0].islower():
            line = t[:m.start()].count('\n') + 1
            bad.append('%s:%d  %s.%s not found in %s' % (f.split('/')[-1], line, o, name, ', '.join(x.split('/')[-1] for x in objs[o])))
for b in sorted(set(bad)): print('MISSING', b)
print('CHECK FAILED: %d missing reference(s)' % len(set(bad)) if bad else 'CHECK OK')
sys.exit(1 if bad else 0)
