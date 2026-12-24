import os, re
RES = "Android/app/src/main/res"
for folder in sorted(os.listdir(RES)):
    if folder == "values" or not folder.startswith("values"):
        continue
    fn = os.path.join(RES, folder, "strings_space_sound.xml")
    if not os.path.exists(fn):
        print(f"[SKIP] {folder}: no strings_space_sound.xml"); continue
    s = open(fn, encoding="utf-8").read()
    if 'name="space_snd_en"' in s:
        print(f"[OK] {folder}"); continue
    def get(name):
        m = re.search(r'<string name="%s">(.*?)</string>' % re.escape(name), s, re.S)
        return m.group(1) if m else None
    label, tip = get("space_snd"), get("space_snd_tip")
    if not label or not tip:
        print(f"[SKIP] {folder}: missing space_snd/tip"); continue
    ins = f'\n    <string name="space_snd_en">{label}</string>\n    <string name="space_snd_en_tip">{tip}</string>'
    s2 = s.replace("</resources>", ins + "\n</resources>", 1)
    open(fn, "w", encoding="utf-8").write(s2)
    print(f"[UP] {folder}: +space_snd_en / _tip")
