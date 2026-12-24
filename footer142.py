import os, re, glob

RES    = "Android/app/src/main/res"
KOTLIN = "Android/app/src/main/kotlin/app/vikey/ui/BuildNotesFooter.kt"

texts = {
 "values":    "Space bar sound in all 15 languages",
 "values-vi": "Âm thanh phím cách đủ 15 ngôn ngữ",
 "values-zh": "空格键声音支持全部 15 种语言",
 "values-ru": "Звук пробела на всех 15 языках",
 "values-be": "Гук прабелу на ўсіх 15 мовах",
 "values-cs": "Zvuk mezerníku ve všech 15 jazycích",
 "values-de": "Leertastenklang in allen 15 Sprachen",
 "values-fr": "Son de la barre d\\'espace dans les 15 langues",
 "values-hi": "सभी 15 भाषाओं में स्पेस बार की आवाज़",
 "values-ja": "スペースバーのサウンドを全15言語で",
 "values-km": "សំឡេងគ្រាប់ចុចចន្លោះជា 15 ភាសា",
 "values-ko": "15개 언어 모두에서 스페이스 바 소리",
 "values-lo": "ສຽງແທບບາຣ໌ໃນທັງ 15 ພາສາ",
 "values-ta": "அனைத்து 15 மொழிகளிலும் ஸ்பேஸ் பார் ஒலி",
 "values-uk": "Звук пробілу всіма 15 мовами",
}

for folder in sorted(os.listdir(RES)):
    if not folder.startswith("values") or folder not in texts:
        continue
    txt = texts[folder]
    d = os.path.join(RES, folder)
    hit = None
    for fn in glob.glob(os.path.join(d, "*.xml")):
        s = open(fn, encoding="utf-8").read()
        if 'name="bn_numrow_default"' in s:
            hit = (fn, s); break
    if not hit:
        print(f"[SKIP] {folder}: no bn_numrow_default"); continue
    fn, s = hit
    if 'name="bn_space_snd_15"' in s:
        print(f"[OK] {folder}: already has bn_space_snd_15"); continue
    m = re.search(r'^([ \t]*)<string name="bn_numrow_default"[^>]*>.*?</string>[ \t]*$', s, re.M)
    if not m:
        print(f"[WARN] {folder}: pattern not matched in {fn}"); continue
    indent = m.group(1)
    s2 = s[:m.end()] + f'\n{indent}<string name="bn_space_snd_15">{txt}</string>' + s[m.end():]
    open(fn, "w", encoding="utf-8").write(s2)
    print(f"[UP] {folder}: {os.path.basename(fn)}")

k = open(KOTLIN, encoding="utf-8").read()
if "bn_space_snd_15" in k:
    print("[OK] kotlin already has 1.0.42 line")
else:
    k2 = re.sub(r'([ \t]*)("1\.0\.41" to R\.string\.bn_numrow_default,\n)',
                r'\1\2\1"1.0.42" to R.string.bn_space_snd_15,\n', k, count=1)
    open(KOTLIN, "w", encoding="utf-8").write(k2)
    print("[UP] BuildNotesFooter.kt: +1.0.42 bn_space_snd_15")
