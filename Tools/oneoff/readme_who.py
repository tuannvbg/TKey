#!/usr/bin/env python3
"""Add the "Who built what" section (Vikey / TKey) and the "tested on a real phone" sentence to the 15 READMEs.
Insert only: existing images, videos and tables are left alone. Safe to run again.
Usage:  python3 readme_who.py [folder with the READMEs, default .]
"""
import sys, pathlib

COMMIT = "ccfce22"
M1 = "<!-- who-did-what -->"
M2 = "<!-- tested-on-real-phone -->"

L = {}
L["en"] = dict(
 h="Who built what",
 proof="You can verify this in the git history: the last Vikey commit before TKey started is `%s`; everything after it is TKey." % COMMIT,
 it="From Vikey (inherited)",
 inh=["Typing engine with Telex and Simple Telex",
  "Auto English/Vietnamese switching and “English for web, email”",
  "Spell check, restore the key when the word is invalid, modern tone placement (hoà/hòa)",
  "Word suggestions, auto-correct, auto-capitalise",
  "Haptic feedback and the double-space period",
  "Teencode, code and slang handling; emoji panel with bilingual search"],
 at="Added by TKey",
 add=["Notes, clipboard history and text shortcuts",
  "Emoji on the suggestion strip, phrase suggestions, learned words, calculator, case and diacritics tool",
  "VNI and mixed typing styles, Typing lessons, Practice room, automatic circumflex (experimental)",
  "Themes, number row, developer row, key size, one-handed mode",
  "The key beside the space bar (Vikey only had “switch keyboard”; TKey adds period, TKey settings, notes), key sounds and typing feel",
  "Typing effects, seasonal effects, festivals and fireworks",
  "Apps that turn TKey off, per-app language, JSON export and import",
  "15 interface languages, no Internet permission"],
 rd="Every TKey feature is tested on a real phone and debugged by Tuấn Nguyễn before release; Perplexity AI helps write the code and documentation.")
L["vi"] = dict(
 h="Ai làm gì",
 proof="Có thể tự kiểm chứng trong lịch sử git: commit cuối của Vikey trước khi TKey bắt đầu là `%s`; mọi thứ sau đó là của TKey." % COMMIT,
 it="Kế thừa từ Vikey",
 inh=["Bộ máy gõ với Telex và Simple Telex",
  "Tự chuyển Anh/Việt và “Tiếng Anh cho web, email”",
  "Kiểm tra chính tả, trả lại phím khi từ sai, đặt dấu kiểu mới (hoà/hòa)",
  "Gợi ý từ, tự sửa lỗi gõ, tự viết hoa",
  "Rung khi gõ và nhấn đúp dấu cách ra dấu chấm",
  "Xử lý teencode, mã lập trình, từ lóng; bảng emoji tìm kiếm song ngữ"],
 at="TKey tự phát triển",
 add=["Ghi chú, bảng nhớ tạm, gõ tắt",
  "Emoji trên dải gợi ý, gợi ý cụm từ, từ đã học, máy tính nhẩm, công cụ đổi hoa/thường và bỏ dấu",
  "Kiểu gõ VNI và hỗn hợp, Học gõ, Phòng gõ thử, Tự đóng mũ (thử nghiệm)",
  "Giao diện màu, hàng số, hàng phím lập trình viên, cỡ bàn phím, chế độ một tay",
  "Phím cạnh dấu cách (Vikey chỉ có nút chuyển bàn phím; TKey thêm dấu chấm, cài đặt TKey, ghi chú), âm thanh phím và cảm giác gõ",
  "Hiệu ứng gõ phím, hiệu ứng mùa, lễ hội và pháo hoa",
  "Ứng dụng tắt TKey, ngôn ngữ theo từng ứng dụng, xuất và nhập JSON",
  "15 ngôn ngữ giao diện, không có quyền Internet"],
 rd="Mọi tính năng của TKey đều được Tuấn Nguyễn thử trên máy thật và tự gỡ lỗi trước khi phát hành; Perplexity AI hỗ trợ viết mã và tài liệu.")
L["zh"] = dict(
 h="分工说明",
 proof="可在 git 历史中自行验证：TKey 开始之前 Vikey 的最后一个提交是 `%s`，其后的一切都是 TKey 的。" % COMMIT,
 it="继承自 Vikey",
 inh=["支持 Telex 和 Simple Telex 的输入引擎",
  "英/越自动切换，以及“网页、邮箱使用英语”",
  "拼写检查、单词无效时恢复按键、新式声调位置（hoà/hòa）",
  "单词建议、自动纠错、自动大写",
  "按键震动，以及连按两次空格输入句号",
  "处理 teencode、代码和俚语；支持双语搜索的表情面板"],
 at="TKey 新增",
 add=["笔记、剪贴板历史、文本快捷输入",
  "建议栏上的表情、短语建议、已学单词、计算器、大小写与去声调工具",
  "VNI 和混合输入方式、输入练习、试打室、自动加帽子符号（实验性）",
  "主题配色、数字行、开发者按键行、键盘大小、单手模式",
  "空格键旁的按键（Vikey 只有“切换键盘”；TKey 增加句号、TKey 设置、笔记）、按键音效和打字手感",
  "打字特效、季节特效、节日与烟花",
  "关闭 TKey 的应用、按应用设置语言、JSON 导出与导入",
  "15 种界面语言，无互联网权限"],
 rd="TKey 的每个功能在发布前都由 Tuấn Nguyễn 在真机上测试并自行调试；Perplexity AI 协助编写代码和文档。")
L["ru"] = dict(
 h="Кто что сделал",
 proof="Проверить можно в истории git: последний коммит Vikey перед началом TKey — `%s`; всё после него принадлежит TKey." % COMMIT,
 it="Унаследовано от Vikey",
 inh=["Движок ввода с Telex и Simple Telex",
  "Автопереключение английский/вьетнамский и «английский для веб-полей и e-mail»",
  "Проверка орфографии, возврат клавиши при неверном слове, новая расстановка тонов (hoà/hòa)",
  "Подсказки слов, автоисправление, автозаглавные",
  "Вибрация при вводе и точка по двойному пробелу",
  "Обработка teencode, кода и сленга; панель эмодзи с двуязычным поиском"],
 at="Добавлено в TKey",
 add=["Заметки, история буфера обмена, текстовые сокращения",
  "Эмодзи в строке подсказок, подсказки фраз, выученные слова, калькулятор, инструмент регистра и диакритики",
  "Стили VNI и смешанный, обучение набору, комната для проб, автоматический циркумфлекс (экспериментально)",
  "Темы, ряд цифр, ряд для разработчиков, размер клавиш, режим одной руки",
  "Клавиша рядом с пробелом (у Vikey была только «сменить клавиатуру»; TKey добавляет точку, настройки TKey, заметки), звуки клавиш и ощущение набора",
  "Эффекты набора, сезонные эффекты, праздники и фейерверки",
  "Приложения, где TKey отключён, язык для каждого приложения, экспорт и импорт JSON",
  "15 языков интерфейса, без разрешения на Интернет"],
 rd="Каждая функция TKey перед выпуском проверяется Tuấn Nguyễn на настоящем телефоне и отлаживается им лично; Perplexity AI помогает писать код и документацию.")
L["fr"] = dict(
 h="Qui a fait quoi",
 proof="Vous pouvez le vérifier dans l’historique git : le dernier commit de Vikey avant le début de TKey est `%s` ; tout ce qui suit est TKey." % COMMIT,
 it="Hérité de Vikey",
 inh=["Moteur de saisie avec Telex et Simple Telex",
  "Bascule automatique anglais/vietnamien et « anglais pour le web et l’e-mail »",
  "Vérification orthographique, restitution de la touche si le mot est invalide, placement moderne des tons (hoà/hòa)",
  "Suggestions de mots, correction automatique, majuscules automatiques",
  "Retour haptique et point par double espace",
  "Gestion du teencode, du code et de l’argot ; panneau d’emojis avec recherche bilingue"],
 at="Ajouté par TKey",
 add=["Notes, historique du presse-papiers, raccourcis de texte",
  "Emojis dans la barre de suggestions, suggestions d’expressions, mots appris, calculatrice, outil majuscules/minuscules et diacritiques",
  "Modes de saisie VNI et mixte, leçons de saisie, salle d’essai, accent circonflexe automatique (expérimental)",
  "Thèmes, rangée de chiffres, rangée développeur, taille des touches, mode une main",
  "Touche à côté de la barre d’espace (Vikey n’avait que « changer de clavier » ; TKey ajoute le point, les réglages de TKey, les notes), sons des touches et ressenti de frappe",
  "Effets de frappe, effets saisonniers, fêtes et feux d’artifice",
  "Applications où TKey est désactivé, langue par application, export et import JSON",
  "15 langues d’interface, aucune permission Internet"],
 rd="Chaque fonction de TKey est testée sur un vrai téléphone et déboguée par Tuấn Nguyễn avant la publication ; Perplexity AI aide à écrire le code et la documentation.")
L["de"] = dict(
 h="Wer was gemacht hat",
 proof="Das lässt sich im Git-Verlauf prüfen: Der letzte Vikey-Commit vor dem Start von TKey ist `%s`; alles danach stammt von TKey." % COMMIT,
 it="Von Vikey übernommen",
 inh=["Eingabe-Engine mit Telex und Simple Telex",
  "Automatischer Wechsel Englisch/Vietnamesisch und „Englisch für Web und E-Mail“",
  "Rechtschreibprüfung, Taste zurückgeben bei ungültigem Wort, moderne Tonsetzung (hoà/hòa)",
  "Wortvorschläge, Autokorrektur, automatische Großschreibung",
  "Haptisches Feedback und Punkt durch doppeltes Leerzeichen",
  "Umgang mit Teencode, Code und Slang; Emoji-Panel mit zweisprachiger Suche"],
 at="Von TKey hinzugefügt",
 add=["Notizen, Zwischenablage-Verlauf, Textkürzel",
  "Emojis in der Vorschlagsleiste, Phrasenvorschläge, gelernte Wörter, Taschenrechner, Werkzeug für Groß-/Kleinschreibung und Diakritika",
  "Eingabearten VNI und gemischt, Tipp-Lektionen, Übungsraum, automatischer Zirkumflex (experimentell)",
  "Designs, Zahlenreihe, Entwicklerreihe, Tastengröße, Einhandmodus",
  "Taste neben der Leertaste (bei Vikey nur „Tastatur wechseln“; TKey ergänzt Punkt, TKey-Einstellungen, Notizen), Tastentöne und Tippgefühl",
  "Tippeffekte, Saisoneffekte, Feste und Feuerwerk",
  "Apps, in denen TKey aus ist, Sprache pro App, JSON-Export und -Import",
  "15 Oberflächensprachen, keine Internet-Berechtigung"],
 rd="Jede TKey-Funktion wird vor der Veröffentlichung von Tuấn Nguyễn auf einem echten Telefon getestet und selbst debuggt; Perplexity AI hilft beim Schreiben von Code und Dokumentation.")
L["uk"] = dict(
 h="Хто що зробив",
 proof="Це можна перевірити в історії git: останній коміт Vikey перед початком TKey — `%s`; усе після нього належить TKey." % COMMIT,
 it="Успадковано від Vikey",
 inh=["Рушій введення з Telex і Simple Telex",
  "Автоперемикання англійська/в’єтнамська та «англійська для веб-полів і e-mail»",
  "Перевірка правопису, повернення клавіші за недійсного слова, нова розстановка тонів (hoà/hòa)",
  "Підказки слів, автовиправлення, автоматичні великі літери",
  "Вібровідгук і крапка подвійним пробілом",
  "Обробка teencode, коду та сленгу; панель емодзі з двомовним пошуком"],
 at="Додано в TKey",
 add=["Нотатки, історія буфера обміну, текстові скорочення",
  "Емодзі в рядку підказок, підказки фраз, вивчені слова, калькулятор, інструмент регістру та діакритики",
  "Стилі VNI і змішаний, навчання набору, кімната для проб, автоматичний циркумфлекс (експериментально)",
  "Теми, ряд цифр, ряд для розробників, розмір клавіш, режим однієї руки",
  "Клавіша поруч із пробілом (у Vikey була лише «змінити клавіатуру»; TKey додає крапку, налаштування TKey, нотатки), звуки клавіш і відчуття набору",
  "Ефекти набору, сезонні ефекти, свята та феєрверки",
  "Застосунки, де TKey вимкнено, мова для кожного застосунку, експорт та імпорт JSON",
  "15 мов інтерфейсу, без дозволу на Інтернет"],
 rd="Кожну функцію TKey перед випуском перевіряє на справжньому телефоні та налагоджує Tuấn Nguyễn; Perplexity AI допомагає писати код і документацію.")
L["cs"] = dict(
 h="Kdo co udělal",
 proof="Ověřit to můžete v historii gitu: poslední commit Vikey před začátkem TKey je `%s`; vše po něm je TKey." % COMMIT,
 it="Zděděno z Vikey",
 inh=["Vstupní jádro s Telex a Simple Telex",
  "Automatické přepínání angličtina/vietnamština a „angličtina pro web a e-mail“",
  "Kontrola pravopisu, vrácení klávesy při neplatném slovu, moderní umístění tónů (hoà/hòa)",
  "Návrhy slov, automatické opravy, automatická velká písmena",
  "Haptická odezva a tečka dvojitou mezerou",
  "Zpracování teencode, kódu a slangu; panel emoji s dvojjazyčným hledáním"],
 at="Přidáno v TKey",
 add=["Poznámky, historie schránky, textové zkratky",
  "Emoji v liště návrhů, návrhy frází, naučená slova, kalkulačka, nástroj pro velikost písmen a diakritiku",
  "Styly psaní VNI a smíšený, lekce psaní, zkušebna, automatická stříška (experimentální)",
  "Motivy, číselná řada, řada pro vývojáře, velikost kláves, režim jedné ruky",
  "Klávesa vedle mezerníku (Vikey měl jen „přepnout klávesnici“; TKey přidává tečku, nastavení TKey, poznámky), zvuky kláves a pocit z psaní",
  "Efekty psaní, sezónní efekty, svátky a ohňostroje",
  "Aplikace, kde je TKey vypnutý, jazyk pro každou aplikaci, export a import JSON",
  "15 jazyků rozhraní, žádné oprávnění k internetu"],
 rd="Každou funkci TKey před vydáním testuje na skutečném telefonu a ladí Tuấn Nguyễn; Perplexity AI pomáhá psát kód a dokumentaci.")
L["ja"] = dict(
 h="役割分担",
 proof="git の履歴で確認できます。TKey が始まる前の Vikey の最後のコミットは `%s` で、それ以降はすべて TKey のものです。" % COMMIT,
 it="Vikey から引き継いだもの",
 inh=["Telex と Simple Telex に対応した入力エンジン",
  "英語/ベトナム語の自動切り替えと「Web・メールは英語」",
  "スペルチェック、無効な語でのキー復元、新式の声調位置（hoà/hòa）",
  "単語候補、自動修正、自動大文字化",
  "キー入力の振動とスペース2回でピリオド",
  "teencode・コード・スラングの処理、2言語検索対応の絵文字パネル"],
 at="TKey が追加したもの",
 add=["メモ、クリップボード履歴、テキストショートカット",
  "候補バーの絵文字、フレーズ候補、学習した単語、電卓、大文字/小文字と声調記号の変換ツール",
  "VNI と混合の入力方式、入力レッスン、練習ルーム、自動サーカムフレックス（試験的）",
  "テーマ、数字行、開発者向けキー行、キーサイズ、片手モード",
  "スペースキー横のキー（Vikey は「キーボード切替」のみ。TKey はピリオド、TKey 設定、メモを追加）、キー音と打鍵感",
  "入力エフェクト、季節エフェクト、祭りと花火",
  "TKey をオフにするアプリ、アプリごとの言語、JSON のエクスポートとインポート",
  "15 のインターフェース言語、インターネット権限なし"],
 rd="TKey の機能はすべて、公開前に Tuấn Nguyễn が実機でテストしデバッグしています。Perplexity AI はコードとドキュメントの作成を支援しています。")
L["ko"] = dict(
 h="누가 무엇을 만들었나",
 proof="git 기록에서 직접 확인할 수 있습니다. TKey가 시작되기 전 Vikey의 마지막 커밋은 `%s`이며, 그 이후는 모두 TKey의 것입니다." % COMMIT,
 it="Vikey에서 물려받은 것",
 inh=["Telex와 Simple Telex를 지원하는 입력 엔진",
  "영어/베트남어 자동 전환과 “웹·이메일은 영어”",
  "맞춤법 검사, 잘못된 단어일 때 키 복원, 새 성조 위치(hoà/hòa)",
  "단어 추천, 자동 수정, 자동 대문자",
  "입력 진동과 스페이스 두 번으로 마침표",
  "teencode·코드·속어 처리, 두 언어 검색을 지원하는 이모지 패널"],
 at="TKey가 추가한 것",
 add=["메모, 클립보드 기록, 텍스트 단축 입력",
  "추천 바의 이모지, 구절 추천, 학습한 단어, 계산기, 대소문자 및 성조 기호 도구",
  "VNI 및 혼합 입력 방식, 입력 학습, 연습실, 자동 곡절 부호(실험적)",
  "테마, 숫자 줄, 개발자 키 줄, 키 크기, 한 손 모드",
  "스페이스 바 옆 키(Vikey는 “키보드 전환”만 있었고, TKey는 마침표, TKey 설정, 메모를 추가), 키 소리와 타자감",
  "입력 효과, 계절 효과, 축제와 불꽃놀이",
  "TKey를 끄는 앱, 앱별 언어, JSON 내보내기와 가져오기",
  "15개 인터페이스 언어, 인터넷 권한 없음"],
 rd="TKey의 모든 기능은 출시 전에 Tuấn Nguyễn이 실제 휴대폰에서 테스트하고 직접 디버깅합니다. Perplexity AI는 코드와 문서 작성을 돕습니다.")
L["km"] = dict(
 h="អ្នកណាធ្វើអ្វី",
 proof="អ្នកអាចផ្ទៀងផ្ទាត់បាននៅក្នុងប្រវត្តិ git៖ commit ចុងក្រោយរបស់ Vikey មុន TKey ចាប់ផ្តើមគឺ `%s`; អ្វីៗទាំងអស់បន្ទាប់ពីនោះជារបស់ TKey។" % COMMIT,
 it="ទទួលមរតកពី Vikey",
 inh=["ម៉ាស៊ីនវាយជាមួយ Telex និង Simple Telex",
  "ប្តូរអង់គ្លេស/វៀតណាមដោយស្វ័យប្រវត្តិ និង “អង់គ្លេសសម្រាប់គេហទំព័រ និងអ៊ីមែល”",
  "ពិនិត្យអក្ខរាវិរុទ្ធ ស្តារគ្រាប់ចុចវិញពេលពាក្យមិនត្រឹមត្រូវ និងការដាក់សញ្ញាសម្លេងបែបថ្មី (hoà/hòa)",
  "ការណែនាំពាក្យ កែស្វ័យប្រវត្តិ និងអក្សរធំស្វ័យប្រវត្តិ",
  "រំញ័រពេលវាយ និងចុចដកឃ្លាពីរដងបានជាចំណុច",
  "ដោះស្រាយ teencode កូដ និងពាក្យស្លង់; ផ្ទាំងអ៊ីម៉ូជីដែលស្វែងរកបានពីរភាសា"],
 at="បន្ថែមដោយ TKey",
 add=["កំណត់ចំណាំ ប្រវត្តិក្តារតម្បៀតខ្ទាស់ និងផ្លូវកាត់អត្ថបទ",
  "អ៊ីម៉ូជីលើរបារណែនាំ ការណែនាំឃ្លា ពាក្យដែលបានរៀន ម៉ាស៊ីនគិតលេខ និងឧបករណ៍អក្សរធំ/តូច និងសញ្ញាសម្លេង",
  "របៀបវាយ VNI និងចម្រុះ មេរៀនវាយ បន្ទប់សាកល្បង និងដាក់សញ្ញាមួកស្វ័យប្រវត្តិ (ពិសោធន៍)",
  "ស្បែក/ពណ៌ ជួរលេខ ជួរគ្រាប់ចុចសម្រាប់អ្នកអភិវឌ្ឍន៍ ទំហំគ្រាប់ចុច និងរបៀបប្រើដៃម្ខាង",
  "គ្រាប់ចុចក្បែរគ្រាប់ដកឃ្លា (Vikey មានតែ “ប្តូរក្តារចុច”; TKey បន្ថែមចំណុច ការកំណត់ TKey និងកំណត់ចំណាំ) សំឡេងគ្រាប់ចុច និងអារម្មណ៍នៃការវាយ",
  "បែបផែនពេលវាយ បែបផែនតាមរដូវ ពិធីបុណ្យ និងកាំជ្រួច",
  "កម្មវិធីដែលបិទ TKey ភាសាតាមកម្មវិធីនីមួយៗ និងនាំចេញ/នាំចូល JSON",
  "ភាសាចំណុចប្រទាក់ ១៥ ហើយគ្មានការអនុញ្ញាតអ៊ីនធឺណិត"],
 rd="មុខងារទាំងអស់របស់ TKey ត្រូវបាន Tuấn Nguyễn សាកល្បងលើទូរសព្ទពិតប្រាកដ និងដោះស្រាយកំហុសដោយខ្លួនឯងមុនចេញផ្សាយ; Perplexity AI ជួយសរសេរកូដ និងឯកសារ។")
L["lo"] = dict(
 h="ໃຜເຮັດຫຍັງ",
 proof="ທ່ານສາມາດກວດສອບໄດ້ໃນປະຫວັດ git: commit ສຸດທ້າຍຂອງ Vikey ກ່ອນ TKey ເລີ່ມແມ່ນ `%s`; ທຸກຢ່າງຫຼັງຈາກນັ້ນແມ່ນຂອງ TKey." % COMMIT,
 it="ສືບທອດມາຈາກ Vikey",
 inh=["ເຄື່ອງຈັກພິມດ້ວຍ Telex ແລະ Simple Telex",
  "ສະຫຼັບອັງກິດ/ຫວຽດນາມອັດຕະໂນມັດ ແລະ “ພາສາອັງກິດສຳລັບເວັບ ແລະ ອີເມວ”",
  "ກວດການສະກົດ, ຄືນປຸ່ມເມື່ອຄຳບໍ່ຖືກຕ້ອງ, ການວາງວັນນະຍຸດແບບໃໝ່ (hoà/hòa)",
  "ແນະນຳຄຳ, ແກ້ໄຂອັດຕະໂນມັດ, ຕົວພິມໃຫຍ່ອັດຕະໂນມັດ",
  "ສັ່ນເມື່ອພິມ ແລະ ກົດຍະຫວ່າງສອງເທື່ອເປັນຈຸດ",
  "ຈັດການ teencode, ໂຄດ ແລະ ຄຳແສລງ; ແຜງອີໂມຈິທີ່ຄົ້ນຫາໄດ້ສອງພາສາ"],
 at="ເພີ່ມໂດຍ TKey",
 add=["ບັນທຶກ, ປະຫວັດຄລິບບອດ ແລະ ທາງລັດຂໍ້ຄວາມ",
  "ອີໂມຈິເທິງແຖບແນະນຳ, ແນະນຳປະໂຫຍກ, ຄຳທີ່ຮຽນຮູ້, ເຄື່ອງຄິດເລກ ແລະ ເຄື່ອງມືຕົວພິມໃຫຍ່/ນ້ອຍ ແລະ ວັນນະຍຸດ",
  "ແບບພິມ VNI ແລະ ປະສົມ, ບົດຮຽນພິມ, ຫ້ອງທົດລອງພິມ ແລະ ໃສ່ໝວກອັດຕະໂນມັດ (ທົດລອງ)",
  "ຊຸດສີ, ແຖວຕົວເລກ, ແຖວປຸ່ມນັກພັດທະນາ, ຂະໜາດປຸ່ມ ແລະ ໂໝດມືດຽວ",
  "ປຸ່ມຂ້າງປຸ່ມຍະຫວ່າງ (Vikey ມີພຽງ “ປ່ຽນແປ້ນພິມ”; TKey ເພີ່ມຈຸດ, ການຕັ້ງຄ່າ TKey ແລະ ບັນທຶກ), ສຽງປຸ່ມ ແລະ ຄວາມຮູ້ສຶກໃນການພິມ",
  "ເອັບເຟັກຕອນພິມ, ເອັບເຟັກຕາມລະດູ, ເທດສະການ ແລະ ບັ້ງໄຟດອກ",
  "ແອັບທີ່ປິດ TKey, ພາສາຕາມແຕ່ລະແອັບ, ສົ່ງອອກ ແລະ ນຳເຂົ້າ JSON",
  "15 ພາສາອິນເຕີເຟດ ແລະ ບໍ່ມີສິດອິນເຕີເນັດ"],
 rd="ທຸກຄຸນສົມບັດຂອງ TKey ຖືກ Tuấn Nguyễn ທົດສອບເທິງໂທລະສັບຈິງ ແລະ ແກ້ຂໍ້ຜິດພາດເອງກ່ອນເຜີຍແຜ່; Perplexity AI ຊ່ວຍຂຽນໂຄດ ແລະ ເອກະສານ.")
L["hi"] = dict(
 h="किसने क्या बनाया",
 proof="आप इसे git इतिहास में खुद जाँच सकते हैं: TKey शुरू होने से पहले Vikey का आख़िरी commit `%s` है; उसके बाद का सब कुछ TKey का है।" % COMMIT,
 it="Vikey से विरासत में मिला",
 inh=["Telex और Simple Telex वाला टाइपिंग इंजन",
  "अंग्रेज़ी/वियतनामी का स्वतः बदलाव और “वेब व ईमेल के लिए अंग्रेज़ी”",
  "वर्तनी जाँच, अमान्य शब्द पर कुंजी लौटाना, नई स्वर-चिह्न स्थिति (hoà/hòa)",
  "शब्द सुझाव, स्वतः सुधार, स्वतः बड़े अक्षर",
  "टाइप करते समय कंपन और दो बार स्पेस दबाने पर पूर्ण विराम",
  "teencode, कोड और स्लैंग का संचालन; दो भाषाओं में खोज वाला इमोजी पैनल"],
 at="TKey ने जोड़ा",
 add=["नोट्स, क्लिपबोर्ड इतिहास और टेक्स्ट शॉर्टकट",
  "सुझाव पट्टी पर इमोजी, वाक्यांश सुझाव, सीखे हुए शब्द, कैलकुलेटर, बड़े/छोटे अक्षर और स्वर-चिह्न टूल",
  "VNI और मिश्रित टाइपिंग शैली, टाइपिंग पाठ, अभ्यास कक्ष, स्वतः सर्कमफ्लेक्स (प्रायोगिक)",
  "थीम, नंबर पंक्ति, डेवलपर कुंजी पंक्ति, कुंजी आकार, एक हाथ मोड",
  "स्पेस बार के पास की कुंजी (Vikey में केवल “कीबोर्ड बदलें” था; TKey पूर्ण विराम, TKey सेटिंग और नोट्स जोड़ता है), कुंजी ध्वनि और टाइपिंग का एहसास",
  "टाइपिंग प्रभाव, मौसमी प्रभाव, त्योहार और आतिशबाज़ी",
  "ऐसे ऐप जहाँ TKey बंद रहता है, हर ऐप की अलग भाषा, JSON निर्यात और आयात",
  "15 इंटरफ़ेस भाषाएँ, इंटरनेट अनुमति नहीं"],
 rd="TKey की हर सुविधा रिलीज़ से पहले Tuấn Nguyễn असली फ़ोन पर परखते हैं और खुद डिबग करते हैं; Perplexity AI कोड और दस्तावेज़ लिखने में मदद करता है।")
L["ta"] = dict(
 h="யார் எதைச் செய்தார்",
 proof="இதை git வரலாற்றில் நீங்களே சரிபார்க்கலாம்: TKey தொடங்குவதற்கு முன் Vikey-யின் கடைசி commit `%s`; அதற்குப் பிறகு உள்ள அனைத்தும் TKey-யுடையவை." % COMMIT,
 it="Vikey-யிலிருந்து பெற்றவை",
 inh=["Telex மற்றும் Simple Telex கொண்ட தட்டச்சு இயந்திரம்",
  "ஆங்கிலம்/வியட்நாமியம் தானாக மாறுதல் மற்றும் “இணையம், மின்னஞ்சலுக்கு ஆங்கிலம்”",
  "எழுத்துப்பிழை சரிபார்ப்பு, தவறான சொல்லில் விசையை மீட்டல், புதிய குறியீட்டு இடம் (hoà/hòa)",
  "சொல் பரிந்துரைகள், தானியங்கி திருத்தம், தானியங்கி பெரிய எழுத்து",
  "தட்டச்சின் போது அதிர்வு மற்றும் இருமுறை இடைவெளி அழுத்தினால் முற்றுப்புள்ளி",
  "teencode, குறியீடு, பேச்சுவழக்கு சொற்களைக் கையாளுதல்; இருமொழித் தேடல் கொண்ட எமோஜி பலகை"],
 at="TKey சேர்த்தவை",
 add=["குறிப்புகள், கிளிப்போர்டு வரலாறு, உரை குறுக்குவழிகள்",
  "பரிந்துரைப் பட்டையில் எமோஜி, சொற்றொடர் பரிந்துரைகள், கற்ற சொற்கள், கால்குலேட்டர், பெரிய/சிறிய எழுத்து மற்றும் குறியீட்டு நீக்கக் கருவி",
  "VNI மற்றும் கலப்பு தட்டச்சு முறைகள், தட்டச்சுப் பாடங்கள், பயிற்சி அறை, தானியங்கி சர்கம்ஃப்ளெக்ஸ் (சோதனை)",
  "தீம்கள், எண் வரிசை, டெவலப்பர் விசை வரிசை, விசை அளவு, ஒரு கை முறை",
  "இடைவெளி விசைக்கு அருகிலுள்ள விசை (Vikey-யில் “விசைப்பலகை மாற்று” மட்டுமே; TKey முற்றுப்புள்ளி, TKey அமைப்புகள், குறிப்புகளைச் சேர்க்கிறது), விசை ஒலிகள் மற்றும் தட்டச்சு உணர்வு",
  "தட்டச்சு விளைவுகள், பருவகால விளைவுகள், திருவிழாக்கள் மற்றும் பட்டாசுகள்",
  "TKey-ஐ நிறுத்தும் பயன்பாடுகள், ஒவ்வொரு பயன்பாட்டுக்கும் தனி மொழி, JSON ஏற்றுமதி மற்றும் இறக்குமதி",
  "15 இடைமுக மொழிகள், இணைய அனுமதி இல்லை"],
 rd="TKey-யின் ஒவ்வொரு அம்சத்தையும் வெளியிடுவதற்கு முன் Tuấn Nguyễn உண்மையான தொலைபேசியில் சோதித்து தானே பிழை திருத்துகிறார்; Perplexity AI குறியீடும் ஆவணங்களும் எழுத உதவுகிறது.")
L["be"] = dict(
 h="Хто што зрабіў",
 proof="Гэта можна праверыць у гісторыі git: апошні каміт Vikey перад пачаткам TKey — `%s`; усё пасля яго належыць TKey." % COMMIT,
 it="Атрымана ад Vikey",
 inh=["Рухавік уводу з Telex і Simple Telex",
  "Аўтапераключэнне англійская/в’етнамская і «англійская для вэб-палёў і e-mail»",
  "Праверка правапісу, вяртанне клавішы пры няправільным слове, новая расстаноўка тонаў (hoà/hòa)",
  "Падказкі слоў, аўтавыпраўленне, аўтаматычныя вялікія літары",
  "Вібрацыя пры наборы і кропка двайным прабелам",
  "Апрацоўка teencode, кода і слэнгу; панэль эмодзі з двухмоўным пошукам"],
 at="Дададзена ў TKey",
 add=["Нататкі, гісторыя буфера абмену, тэкставыя скарачэнні",
  "Эмодзі ў радку падказак, падказкі фраз, вывучаныя словы, калькулятар, інструмент рэгістра і дыякрытыкі",
  "Стылі VNI і змешаны, навучанне набору, пакой для спроб, аўтаматычны цыркумфлекс (эксперыментальна)",
  "Тэмы, рад лічбаў, рад для распрацоўшчыкаў, памер клавіш, рэжым адной рукі",
  "Клавіша каля прабелу (у Vikey была толькі «змяніць клавіятуру»; TKey дадае кропку, налады TKey, нататкі), гукі клавіш і адчуванне набору",
  "Эфекты набору, сезонныя эфекты, святы і феерверкі",
  "Праграмы, дзе TKey выключаны, мова для кожнай праграмы, экспарт і імпарт JSON",
  "15 моў інтэрфейсу, без дазволу на Інтэрнэт"],
 rd="Кожную функцыю TKey перад выпускам правярае на сапраўдным тэлефоне і адладжвае Tuấn Nguyễn; Perplexity AI дапамагае пісаць код і дакументацыю.")

def fname(code):
    return "README.md" if code == "en" else "README.%s.md" % code

def block1(d):
    out = [M1, "", "### " + d["h"], "", d["proof"], "", "**%s**" % d["it"], ""]
    out += ["- " + x for x in d["inh"]]
    out += ["", "**%s**" % d["at"], ""]
    out += ["- " + x for x in d["add"]]
    return "\n".join(out)

def block2(d):
    return M2 + "\n\n" + d["rd"]

def insert_at_section_end(lines, head_prefix, block):
    start = next((i for i, l in enumerate(lines) if l.startswith(head_prefix)), None)
    if start is None:
        return None
    end = next((i for i in range(start + 1, len(lines)) if lines[i].startswith("## ")), len(lines))
    j = end
    while j > start + 1 and lines[j - 1].strip() == "":
        j -= 1
    return lines[:j] + [""] + block.split("\n") + [""] + lines[end:]

def main():
    root = pathlib.Path(sys.argv[1] if len(sys.argv) > 1 else ".")
    for code, d in L.items():
        p = root / fname(code)
        if not p.exists():
            print("MISSING ", p); continue
        t = p.read_text(encoding="utf-8")
        nl = "\r\n" if "\r\n" in t else "\n"
        lines = t.replace("\r\n", "\n").split("\n")
        notes = []
        for marker, prefix, blk in ((M1, "## 🤝", block1(d)), (M2, "## 🤖", block2(d))):
            if marker in "\n".join(lines):
                notes.append("already there"); continue
            res = insert_at_section_end(lines, prefix, blk)
            if res is None:
                notes.append("HEADING NOT FOUND " + prefix); continue
            lines = res; notes.append("inserted")
        new = nl.join(lines)
        if new != t.replace("\r\n", "\n").replace("\n", nl):
            p.write_text(new, encoding="utf-8", newline="")
        print("%-14s %s" % (p.name, ", ".join(notes)))

if __name__ == "__main__":
    main()
