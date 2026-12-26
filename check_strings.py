import os, re, sys, glob
import xml.etree.ElementTree as ET
R = 'Android/app/src/main/res/'
if not os.path.isdir(R):
    print('FAIL: run me from the repo root (', R, 'not found)'); sys.exit(1)
bad = 0
def fail(m):
    global bad; bad += 1; print('FAIL:', m)
def spec(t):
    return sorted(set(re.findall(r'%(\d+\$)?[sdf]', t)))
base, others = {}, []
for f in sorted(glob.glob(R + 'values*/strings*.xml')):
    try:
        root = ET.parse(f).getroot()
    except ET.ParseError as e:
        fail('%s is not valid XML (%s); a raw & must be written &amp;' % (f, e)); continue
    d = {}
    for el in root:
        if not isinstance(el.tag, str) or not el.tag.endswith('string'): continue
        n = el.get('name')
        if n in d: fail('%s: name "%s" appears twice' % (f, n))
        d[n] = ''.join(el.itertext())
        if re.search(r"(?<!\\)'", d[n]) and not (d[n].startswith('"') and d[n].endswith('"')): fail('%s: "%s" has an apostrophe without a backslash (write \\\' or the typographic one); the Android build stops on it' % (f, n))
    if f == R + 'values/strings.xml': base = d
    else: others.append((f, d))
for f, d in others:
    for n, t in d.items():
        if n in base and spec(t) != spec(base[n]):
            fail('%s: "%s" uses %s but English uses %s' % (f, n, spec(t) or 'no %s', spec(base[n]) or 'no %s'))
print('strings OK (%d files)' % (len(others) + 1) if not bad else '%d problem(s)' % bad)
sys.exit(1 if bad else 0)
