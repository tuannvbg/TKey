# TKey

[🇻🇳 Tiếng Việt](README.vi.md) · [🇬🇧 English](README.md) · [🇨🇳 中文](README.zh.md) · 🇷🇺 **Русский** · [🇫🇷 Français](README.fr.md) · [🇩🇪 Deutsch](README.de.md) · [🇺🇦 Українська](README.uk.md) · [🇨🇿 Čeština](README.cs.md) · [🇯🇵 日本語](README.ja.md) · [🇰🇷 한국어](README.ko.md) · [🇰🇭 ខ្មែរ](README.km.md) · [🇱🇦 ລາວ](README.lo.md) · [🇮🇳 हिन्दी](README.hi.md) · [🇮🇳 தமிழ்](README.ta.md) · [🇧🇾 Беларуская](README.be.md)

> 🪟 В Windows флаги могут отображаться буквами (VN, GB). Исправьте с помощью [Flag Emoji for Windows Pro](https://github.com/tuannvbg/flag-emoji-for-windows-pro).

**TKey** — вьетнамская клавиатура для Android, независимая ветка Tuấn Nguyễn ([@tuannvbg](https://github.com/tuannvbg)) на основе [Vikey](https://vikey.app) Тони Диня, которая, в свою очередь, основана на OpenKey от Tuyen Mai.

Основу дала команда Vikey и OpenKey: движок ввода, подсказки слов, языковые модели, клавиатура эмодзи, раскладки под поле ввода и угол VI/EN. В декабре 2026 года команда завершила сверку с версией для iOS: модели подсказок, геометрию и цвета клавиатуры, сетку эмодзи и проверку вьетнамской орфографии.

TKey начинается 20 декабря 2026 года. Первый behavioural-патч запретил переключение на вьетнамский при выключенном переключателе; затем появились заметки, сокращения, изучение слов, цветовые темы, VNI вместе с Telex, уроки печати, эффекты праздников и интерфейс на 15 языках — при сохранении быстрого и лёгкого движка Vikey.

<p align="center"><img src="docs/images/02-strip-emoji.jpg" width="300" alt="TKey"></p>

<p align="center">
  <img src="readme_images/style-1-en-telex.jpg" width="180" alt="English Telex">
  <img src="readme_images/style-2-menu.jpg" width="180" alt="Menu">
  <img src="readme_images/style-3-vni-switches-to-vi.jpg" width="180" alt="VNI switches to Vietnamese">
  <img src="readme_images/style-4-typing-vietnamese.jpg" width="180" alt="Typing Vietnamese">
</p>


✨ Что нового в TKey

- Telex, VNI и Telex + VNI, а также авто-ударение
- Подсказки слов, фраз и идиом; изучение ваших слов
- 10 цветовых тем, ряд цифр, режим одной руки, 5 размеров клавиатуры
- Заметки, история буфера обмена и сокращения с {date} {time} {clip}
- Клавиатура эмодзи, визуализация набора и эффекты праздников по лунному календарю
- Уроки вьетнамской печати и интерфейс на 15 языках

## 🤝 TKey и Vikey

- **Vikey** разработан и создан Tony Dinh на основе проекта с открытым кодом **OpenKey** от Tuyen Mai.
- **TKey** — независимая ветка Tuấn Nguyễn на основе Vikey: версию для Android разрабатывает Tuấn Nguyễn, а новые функции созданы методом vibe-coding вместе с Perplexity AI.
- TKey не связан с авторами Vikey и не заменяет Vikey. Оба приложения можно установить рядом (TKey использует собственный идентификатор приложения `io.github.tuannvbg.tkey`).
- Если вам нужно оригинальное приложение, используйте Vikey на [vikey.app](https://vikey.app).

<!-- who-did-what -->

### Кто что сделал

Проверить можно в истории git: последний коммит Vikey перед началом TKey — `ccfce22`; всё после него принадлежит TKey.

**Унаследовано от Vikey**

- Движок ввода с Telex и Simple Telex
- Автопереключение английский/вьетнамский и «английский для веб-полей и e-mail»
- Проверка орфографии, возврат клавиши при неверном слове, новая расстановка тонов (hoà/hòa)
- Подсказки слов, автоисправление, автозаглавные
- Вибрация при вводе и точка по двойному пробелу
- Обработка teencode, кода и сленга; панель эмодзи с двуязычным поиском

**Добавлено в TKey**

- Заметки, история буфера обмена, текстовые сокращения
- Эмодзи в строке подсказок, подсказки фраз, выученные слова, калькулятор, инструмент регистра и диакритики
- Стили VNI и смешанный, обучение набору, комната для проб, автоматический циркумфлекс (экспериментально)
- Темы, ряд цифр, ряд для разработчиков, размер клавиш, режим одной руки
- Клавиша рядом с пробелом (у Vikey была только «сменить клавиатуру»; TKey добавляет точку, настройки TKey, заметки), звуки клавиш и ощущение набора
- Эффекты набора, сезонные эффекты, праздники и фейерверки
- Приложения, где TKey отключён, язык для каждого приложения, экспорт и импорт JSON
- 15 языков интерфейса, без разрешения на Интернет

## 💡 Зачем нужен TKey

Я каждый день пользуюсь Vikey и хотел получить на клавиатуре ещё несколько вещей: быстрые заметки, просмотр недавно скопированного, текстовые сокращения для частых фраз и подсказки эмодзи. TKey сделан именно для этих задач.

## 🤖 Сделано методом vibe-coding

TKey создан методом vibe-coding: бывший программист, пока не знакомый с Kotlin, придумывал идеи и логику, тестировал на реальном устройстве и отлаживал, а код писал [Perplexity AI](https://www.perplexity.ai), на основе Vikey от Tony Dinh. Я рекомендую всем попробовать vibe-coding: он показывает, как быстро совершенствуется ИИ, но тот, кто создаёт приложение, всё равно должен тестировать и отвечать за результат.

<!-- tested-on-real-phone -->

Каждая функция TKey перед выпуском проверяется Tuấn Nguyễn на настоящем телефоне и отлаживается им лично; Perplexity AI помогает писать код и документацию.

## ✨ Добавленные функции

| Функция | Описание |
|---|---|
| 😀 Эмодзи | Эмодзи в строке подсказок при вводе слова ("mưa" даёт 🌧, "xe hơi" даёт 🚗), полная панель эмодзи с поиском и категориями и «Мои эмодзи» для ваших пар слово-эмодзи. Можно выбрать исходную сетку Vikey или крупные эмодзи. |
| 💬 Подсказки фраз | Сразу после слова строка предлагает его вместе с частым продолжением ("bão" даёт "bão táp"); нажмите, чтобы добавить оба. TKey запоминает ваши частые слова только на телефоне и пропускает поля паролей, адресов и почты. Можно добавить свои идиомы и фразы. |
| 📝 Заметки | Сохранение, закрепление, поиск, сортировка, ввод нескольких заметок подряд, предупреждение при выходе без сохранения. |
| 📋 История буфера обмена | История скопированного для повторной вставки; конфиденциальное содержимое (пароли) пропускается. |
| ⚡ Сокращения | Введите сокращение и нажмите пробел, чтобы заменить его полной фразой (например, `vn` превращается в "Việt Nam"); есть закрепление, поиск, сортировка и удаление с подтверждением. |
| 🎨 Темы и ряд цифр | Десять цветных тем и «Автоматически» (по светлому или тёмному режиму), необязательный ряд цифр над буквами и необязательная шестерёнка на строке подсказок, открывающая настройки TKey одним касанием. |
| 🚫 Приложения без TKey | В выбранных приложениях клавиатура вводит ровно то, что вы нажали: без Telex, без подсказок, без автоисправления. Подходит для Termux и игр. |
| 💾 Экспорт и импорт | Резервная копия заметок, сокращений, выученных слов, ваших эмодзи и идиом в файл JSON; импорт объединяет данные и пропускает дубликаты. |
| 🌐 15 языков интерфейса | Настройки, панели клавиатуры и заметки о сборке следуют языку, выбранному для TKey. |
| 🔒 Нет разрешения на Интернет | TKey не запрашивает у Android разрешение на доступ в Интернет, поэтому ничто из набранного не покидает устройство. Заметки, шорткаты и выученные слова хранятся только на телефоне. Проверить можно в настройках Android › Приложения › TKey › Разрешения. |

<p align="center"><img src="docs/images/no-permissions.jpg" width="260" alt="Экран «Разрешения приложения» Android для TKey: ни одно разрешение не выдано и ни одно не отклонено."><br><sub>Экран «Разрешения приложения» Android для TKey: ни одно разрешение не выдано и ни одно не отклонено.</sub></p>

<!-- tkey-news-1.0.42 -->
## Что нового в версии 1.0.42

Выберите Telex, VNI или смешанный стиль **Telex + VNI** (оба сразу). Строка на клавиатуре показывает активный способ ввода. Выбор способа в настройках включает вьетнамский режим, либо можно оставить текущий режим EN/VI.

Экспериментальная опция **автозакрытие знаков** сама закрывает iê, ươ и uô (tieng1 даёт tiếng). Попробуйте её в комнате проб, даже пока она выключена, и включайте, только если понравится. Если вы ещё не знаете Telex или VNI, начните с уроков.

## 🆕 Что нового в 1.0.42

🎬 **Видеообзор**: [Смотреть полный обзор возможностей TKey 1.0.42 (MP4, 04:43)](https://github.com/tuannvbg/TKey/releases/download/v1.0.42/G1REC_2026_1227_015903.mp4)

- **Быстрое переключение стиля и статус**: Меню для мгновенного выбора Telex, Simple Telex 1 и 2, VNI, Telex + VNI; адаптивная строка статуса над клавиатурой.
- **Обучение вьетнамскому набору**: 19 интерактивных упражнений с подсказками клавиш, автооткрытием клавиатуры и восстановлением стиля при выходе.
- **Пробная комната умных диакритик**: Набор сложных дифтонгов (`tiếng`, `người`, `rượu`) без ручных крышечек; быстрое переключение между Telex и VNI.
- **Праздники и грандиозный фейерверк**: 18 вьетнамских и мировых праздников с фейерверками, золотым сиянием и поздравлениями на 15 языках.
- **Настройка строки статуса для праздников**: Индивидуальный переключатель строки стиля набора для каждого праздника и сезона.

<p align="center"><img src="docs/images/16-festive-fireworks-2027.jpg" width="260" alt="Эффект праздничного салюта 2027 в TKey"><br><sub>Грандиозный фейерверк и праздничные поздравления в TKey.</sub></p>

<table>
<tr>
  <td align="center" width="25%"><img src="docs/images/17-learn-typing.jpg" width="180" alt="Обучение набору"><br><sub>Обучение набору</sub></td>
  <td align="center" width="25%"><img src="docs/images/18-room-trial-telex.jpg" width="180" alt="Пробная комната (Telex)"><br><sub>Пробная комната (Telex)</sub></td>
  <td align="center" width="25%"><img src="docs/images/19-room-trial-vni.jpg" width="180" alt="Пробная комната (VNI)"><br><sub>Пробная комната (VNI)</sub></td>
  <td align="center" width="25%"><img src="docs/images/20-typing-status-vni.jpg" width="180" alt="Строка статуса и VNI"><br><sub>Строка статуса и VNI</sub></td>
</tr>
</table>

## 🆕 Что нового в 1.0.41

- Быстрый калькулятор на панели подсказок с понятными сообщениями об ошибках.
- Инструменты регистра и диакритики для выделенного текста.
- Свой язык для каждого приложения.
- Длинный текст на панели прокручивается вбок, длинные фразы скользят, добавлена ячейка NOTE.
- Ползунок «Ощущение набора» и ряд клавиш для программистов.
- Стиль набора VNI.

<p align="center"><img src="docs/images/15-vni-typing-style.jpg" width="260" alt="Выберите VNI в разделе «Typing style» рядом с Telex и Simple Telex."><br><sub>Выберите VNI в разделе «Typing style» рядом с Telex и Simple Telex.</sub></p>

## 📸 Скриншоты

<table>
<tr><td align="center" width="33%"><img src="docs/images/01-telex.jpg" width="200" alt="Набор Telex"><br><sub>Набор Telex</sub></td><td align="center" width="33%"><img src="docs/images/02-strip-emoji.jpg" width="200" alt="Эмодзи в строке подсказок"><br><sub>Эмодзи в строке подсказок</sub></td><td align="center" width="33%"><img src="docs/images/03-emoji-panel.jpg" width="200" alt="Панель эмодзи"><br><sub>Панель эмодзи</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/03b-emoji-large.jpg" width="200" alt="Крупные эмодзи"><br><sub>Крупные эмодзи</sub></td><td align="center" width="33%"><img src="docs/images/04-my-emoji.jpg" width="200" alt="Мои эмодзи"><br><sub>Мои эмодзи</sub></td><td align="center" width="33%"><img src="docs/images/05-notes.jpg" width="200" alt="Заметки"><br><sub>Заметки</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/06-clipboard.jpg" width="200" alt="Буфер обмена"><br><sub>Буфер обмена</sub></td><td align="center" width="33%"><img src="docs/images/07-shortcuts.jpg" width="200" alt="Сокращения"><br><sub>Сокращения</sub></td><td align="center" width="33%"><img src="docs/images/08-themes.jpg" width="200" alt="Темы"><br><sub>Темы</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/09-apps-off.jpg" width="200" alt="Приложения без TKey"><br><sub>Приложения без TKey</sub></td><td align="center" width="33%"><img src="docs/images/10-phrases.jpg" width="200" alt="Подсказки фраз"><br><sub>Подсказки фраз</sub></td><td align="center" width="33%"><img src="docs/images/11-about-credits.jpg" width="200" alt="О приложении и благодарности"><br><sub>О приложении и благодарности</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/12-one-handed-left.jpg" width="200" alt="Режим одной руки: Слева"><br><sub>Режим одной руки: Слева</sub></td><td align="center" width="33%"><img src="docs/images/13-one-handed-right.jpg" width="200" alt="Режим одной руки: Справа"><br><sub>Режим одной руки: Справа</sub></td><td align="center" width="33%"><img src="docs/images/14-settings-keyboard.jpg" width="200" alt="Звук клавиш · Размер клавиатуры · Режим одной руки"><br><sub>Звук клавиш · Размер клавиатуры · Режим одной руки</sub></td></tr>
</table>

## 🌐 15 языков интерфейса

Выберите язык TKey в его настройках.

<table>
<tr><td align="center" width="33%"><a href="README.vi.md"><img src="docs/images/lang-vi.jpg" width="200" alt="Tiếng Việt"></a><br><sub>🇻🇳 <a href="README.vi.md">Tiếng Việt</a></sub></td><td align="center" width="33%"><a href="README.md"><img src="docs/images/lang-en.jpg" width="200" alt="English"></a><br><sub>🇬🇧 <a href="README.md">English</a></sub></td><td align="center" width="33%"><a href="README.zh.md"><img src="docs/images/lang-zh.jpg" width="200" alt="中文"></a><br><sub>🇨🇳 <a href="README.zh.md">中文</a></sub></td></tr>
<tr><td align="center" width="33%"><a href="README.ru.md"><img src="docs/images/lang-ru.jpg" width="200" alt="Русский"></a><br><sub>🇷🇺 <a href="README.ru.md">Русский</a></sub></td><td align="center" width="33%"><a href="README.fr.md"><img src="docs/images/lang-fr.jpg" width="200" alt="Français"></a><br><sub>🇫🇷 <a href="README.fr.md">Français</a></sub></td><td align="center" width="33%"><a href="README.de.md"><img src="docs/images/lang-de.jpg" width="200" alt="Deutsch"></a><br><sub>🇩🇪 <a href="README.de.md">Deutsch</a></sub></td></tr>
<tr><td align="center" width="33%"><a href="README.uk.md"><img src="docs/images/lang-uk.jpg" width="200" alt="Українська"></a><br><sub>🇺🇦 <a href="README.uk.md">Українська</a></sub></td><td align="center" width="33%"><a href="README.cs.md"><img src="docs/images/lang-cs.jpg" width="200" alt="Čeština"></a><br><sub>🇨🇿 <a href="README.cs.md">Čeština</a></sub></td><td align="center" width="33%"><a href="README.ja.md"><img src="docs/images/lang-ja.jpg" width="200" alt="日本語"></a><br><sub>🇯🇵 <a href="README.ja.md">日本語</a></sub></td></tr>
<tr><td align="center" width="33%"><a href="README.ko.md"><img src="docs/images/lang-ko.jpg" width="200" alt="한국어"></a><br><sub>🇰🇷 <a href="README.ko.md">한국어</a></sub></td><td align="center" width="33%"><a href="README.km.md"><img src="docs/images/lang-km.jpg" width="200" alt="ខ្មែរ"></a><br><sub>🇰🇭 <a href="README.km.md">ខ្មែរ</a></sub></td><td align="center" width="33%"><a href="README.lo.md"><img src="docs/images/lang-lo.jpg" width="200" alt="ລາວ"></a><br><sub>🇱🇦 <a href="README.lo.md">ລາວ</a></sub></td></tr>
<tr><td align="center" width="33%"><a href="README.hi.md"><img src="docs/images/lang-hi.jpg" width="200" alt="हिन्दी"></a><br><sub>🇮🇳 <a href="README.hi.md">हिन्दी</a></sub></td><td align="center" width="33%"><a href="README.ta.md"><img src="docs/images/lang-ta.jpg" width="200" alt="தமிழ்"></a><br><sub>🇮🇳 <a href="README.ta.md">தமிழ்</a></sub></td><td align="center" width="33%"><a href="README.be.md"><img src="docs/images/lang-be.jpg" width="200" alt="Беларуская"></a><br><sub>🇧🇾 <a href="README.be.md">Беларуская</a></sub></td></tr>
</table>

## 🔄 Автопереключение английский/вьетнамский

Переключатель **Автопереключение** в настройках управляет всей автоматической сменой языка при наборе:

- **Включено:** клавиатура переключается на английский, когда вы вводите английское слово (например, `ww` и пробел), и возвращается обратно при необходимости. **Пауза 5 секунд** временно отключает это после того, как вы сменили язык вручную.
- **Выключено:** клавиатура **никогда** не меняет язык сама. Пункт «Пауза» затемнён, потому что больше ни на что не влияет. В стандартном Telex `ww` даёт одну букву "w" (введите `www`, чтобы получить "ww").
- **Английский для веба и почты** — отдельная настройка: если включена, поля веб-адреса и почты всегда используют английский независимо от переключателя автопереключения.

## 📱 Платформы

- **Android:** в разработке и проверяется в реальном использовании.
- **iOS и macOS:** соответствующие папки в репозитории — код, унаследованный от Vikey, он **не изменялся и не проверялся в TKey**. У меня нет Mac или Linux, поэтому я попробую на iPhone друзей, когда получится. Всем, у кого есть устройство и кто хочет помочь, буду очень рад.

## 📥 Скачать и установить

Скачайте APK из раздела Assets последнего релиза на странице [Releases](../../releases). После установки откройте «Настройки» телефона, включите клавиатуру TKey и выберите её как текущую.

## 🛡️ Предупреждения Play Protect

TKey пока нет в Google Play, поэтому при первой установке Google Play Protect может показать экраны ниже. Для нового приложения, которого Play Protect ещё не видел, это нормально:

1. **Проверить приложение** («App scan recommended» на скриншоте): Play Protect предлагает отправить APK в Google на проверку безопасности. Нажмите **Проверить приложение**.
2. **Приложение выглядит безопасным** («This app looks safe» на скриншоте): после проверки нажмите **Установить**.

<p>
<img src="docs/images/play-protect-scan.jpg" width="260" alt="Play Protect предлагает проверить TKey">
<img src="docs/images/play-protect-safe.jpg" width="260" alt="Play Protect: приложение выглядит безопасным">
</p>

Вы также можете проверить сами: исходный код открыт в этом репозитории, APK в Releases собираются из него в GitHub Actions и подписаны ключом, SHA-256 которого указан ниже.

## 🐞 Отзывы и сообщения об ошибках

Откройте [Issues](../../issues/new) на GitHub (нужна учётная запись GitHub). Укажите версию (она внизу экрана настроек TKey) и шаги воспроизведения.

## 🙏 Благодарности и лицензия

- Vikey — разработан и создан Tony Dinh.
- OpenKey — Tuyen Mai.
- TKey — независимая ветка Tuấn Nguyễn (@tuannvbg): разработка для Android, новые функции созданы методом vibe-coding вместе с Perplexity AI.
- Исходный код распространяется по лицензии **GPL-3.0**; TKey тоже выпускается по GPL-3.0. См. файл `LICENSE`.
- Хинди, тамильский и белорусский добавлены в благодарность основателям Perplexity AI (Aravind Srinivas, Denis Yarats, Johnny Ho и Andy Konwinski), чьи корни связаны с Индией и Беларусью.

## 🔐 Официальная подпись

Все APK TKey, опубликованные в GitHub Releases, подписаны одним и тем же ключом.

SHA-256: `60:EF:A6:9B:33:24:9F:DD:69:11:46:2B:F9:50:E9:AD:5B:92:EE:46:5E:91:65:A6:0B:6F:58:33:92:78:7E:A2`
