import os, re
RES = "Android/app/src/main/res"
L = {
 "values":    ("When typing Vietnamese", "When typing English"),
 "values-vi": ("Khi gõ tiếng Việt", "Khi gõ tiếng Anh"),
 "values-zh": ("输入越南语时", "输入英语时"),
 "values-ru": ("При вводе на вьетнамском", "При вводе на английском"),
 "values-be": ("Пры ўводзе па-в\\'етнамску", "Пры ўводзе па-ангельску"),
 "values-cs": ("Při psaní vietnamsky", "Při psaní anglicky"),
 "values-de": ("Beim Tippen auf Vietnamesisch", "Beim Tippen auf Englisch"),
 "values-fr": ("En saisie vietnamienne", "En saisie anglaise"),
 "values-hi": ("वियतनामी में टाइप करते समय", "अंग्रेज़ी में टाइप करते समय"),
 "values-ja": ("ベトナム語入力時", "英語入力時"),
 "values-km": ("ពេលវាយជាភាសាវៀតណាម", "ពេលវាយជាភាសាអង់គ្លេស"),
 "values-ko": ("베트남어 입력 시", "영어 입력 시"),
 "values-lo": ("ເມື່ອພິມພາສາຫວຽດ", "ເມື່ອພິມພາສາອັງກິດ"),
 "values-ta": ("வியட்நாமீஸ் தட்டச்சு செய்யும்போது", "ஆங்கிலம் தட்டச்சு செய்யும்போது"),
 "values-uk": ("Під час введення в\\'єтнамською", "Під час введення англійською"),
}
for folder, (vi, en) in L.items():
    fn = os.path.join(RES, folder, "strings_space_sound.xml")
    if not os.path.exists(fn):
        print(f"[SKIP] {folder}"); continue
    s = open(fn, encoding="utf-8").read()
    s = re.sub(r'<string name="space_snd">.*?</string>',
               f'<string name="space_snd">{vi}</string>', s, count=1, flags=re.S)
    if 'name="space_snd_en"' in s:
        s = re.sub(r'<string name="space_snd_en">.*?</string>',
                   f'<string name="space_snd_en">{en}</string>', s, count=1, flags=re.S)
    else:
        s = s.replace("</resources>", f'    <string name="space_snd_en">{en}</string>\n</resources>', 1)
    open(fn, "w", encoding="utf-8").write(s)
    print(f"[UP] {folder}")
