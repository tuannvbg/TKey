# TKey

[🇻🇳 Tiếng Việt](README.vi.md) · [🇬🇧 English](README.md) · [🇨🇳 中文](README.zh.md) · [🇷🇺 Русский](README.ru.md) · [🇫🇷 Français](README.fr.md) · [🇩🇪 Deutsch](README.de.md) · 🇺🇦 **Українська** · [🇨🇿 Čeština](README.cs.md) · [🇯🇵 日本語](README.ja.md) · [🇰🇷 한국어](README.ko.md) · [🇰🇭 ខ្មែរ](README.km.md) · [🇱🇦 ລາວ](README.lo.md) · [🇮🇳 हिन्दी](README.hi.md) · [🇮🇳 தமிழ்](README.ta.md) · [🇧🇾 Беларуская](README.be.md)

> 🪟 У Windows прапори можуть відображатися літерами (VN, GB). Виправте це за допомогою [Flag Emoji for Windows Pro](https://github.com/tuannvbg/flag-emoji-for-windows-pro).

**TKey** — в'єтнамська клавіатура для Android, незалежна гілка Tuấn Nguyễn ([@tuannvbg](https://github.com/tuannvbg)) на основі [Vikey](https://vikey.app) від Tony Dinh, який, своєю чергою, походить від OpenKey від Tuyen Mai.

Основу дала команда Vikey та OpenKey: двигун введення, підказки слів, мовні моделі, клавіатура емодзі, розкладки під поле введення та кут VI/EN. У грудні 2026 року команда завершила звірку з версією для iOS: моделі підказок, геометрію та кольори клавіатури, сітку емодзі й перевірку в'єтнамського правопису.

TKey починається 20 грудня 2026 року. Перший патч поведінки заборонив перемикання на в'єтнамську при вимкненому перемикачі; відтоді додано нотатки, скорочення, вивчення слів, кольорові теми, VNI поряд із Telex, уроки набору, ефекти свят і інтерфейс 15 мовами, зберігаючи швидкий і легкий двигун Vikey.

<p align="center"><img src="docs/images/02-strip-emoji.jpg" width="300" alt="TKey"></p>

<p align="center">
  <img src="readme_images/style-1-en-telex.jpg" width="180" alt="English Telex">
  <img src="readme_images/style-2-menu.jpg" width="180" alt="Menu">
  <img src="readme_images/style-3-vni-switches-to-vi.jpg" width="180" alt="VNI switches to Vietnamese">
  <img src="readme_images/style-4-typing-vietnamese.jpg" width="180" alt="Typing Vietnamese">
</p>


✨ Що додає TKey

- Telex, VNI і Telex + VNI, а також автонаголос
- Підказки слів, фраз і ідіом; вивчення ваших слів
- 10 кольорових тем, ряд цифр, режим однієї руки, 5 розмірів клавіатури
- Нотатки, історія буфера обміну та скорочення з {date} {time} {clip}
- Клавіатура емодзі, візуалізація набору та ефекти свят за місячним календарем
- Уроки в'єтнамського набору та інтерфейс 15 мовами

## 🤝 TKey і Vikey

- **Vikey** розроблений і створений Tony Dinh на основі проєкту з відкритим кодом **OpenKey** від Tuyen Mai.
- **TKey** — незалежна гілка Tuấn Nguyễn на основі Vikey: версію для Android розробляє Tuấn Nguyễn, а нові функції створені методом vibe-coding разом із Perplexity AI.
- TKey не пов’язаний з авторами Vikey і не замінює Vikey. Обидва застосунки можна встановити поруч (TKey має власний ідентифікатор застосунку `io.github.tuannvbg.tkey`).
- Якщо вам потрібен оригінальний застосунок, користуйтеся Vikey на [vikey.app](https://vikey.app).

<!-- who-did-what -->

### Хто що зробив

Це можна перевірити в історії git: останній коміт Vikey перед початком TKey — `ccfce22`; усе після нього належить TKey.

**Успадковано від Vikey**

- Рушій введення з Telex і Simple Telex
- Автоперемикання англійська/в’єтнамська та «англійська для веб-полів і e-mail»
- Перевірка правопису, повернення клавіші за недійсного слова, нова розстановка тонів (hoà/hòa)
- Підказки слів, автовиправлення, автоматичні великі літери
- Вібровідгук і крапка подвійним пробілом
- Обробка teencode, коду та сленгу; панель емодзі з двомовним пошуком

**Додано в TKey**

- Нотатки, історія буфера обміну, текстові скорочення
- Емодзі в рядку підказок, підказки фраз, вивчені слова, калькулятор, інструмент регістру та діакритики
- Стилі VNI і змішаний, навчання набору, кімната для проб, автоматичний циркумфлекс (експериментально)
- Теми, ряд цифр, ряд для розробників, розмір клавіш, режим однієї руки
- Клавіша поруч із пробілом (у Vikey була лише «змінити клавіатуру»; TKey додає крапку, налаштування TKey, нотатки), звуки клавіш і відчуття набору
- Ефекти набору, сезонні ефекти, свята та феєрверки
- Застосунки, де TKey вимкнено, мова для кожного застосунку, експорт та імпорт JSON
- 15 мов інтерфейсу, без дозволу на Інтернет

## 💡 Навіщо потрібен TKey

Я щодня користуюся Vikey і хотів мати на клавіатурі ще кілька речей: швидкі нотатки, перегляд щойно скопійованого, текстові скорочення для частих фраз і підказки емодзі. TKey створено саме для цих потреб.

## 🤖 Створено методом vibe-coding

TKey створено методом vibe-coding: колишній професійний програміст, який лише знайомиться з Kotlin, описував ідеї та логіку, тестував на справжньому пристрої й налагоджував, а код писав [Perplexity AI](https://www.perplexity.ai) на основі Vikey від Tony Dinh. Раджу всім спробувати vibe-coding, бо він показує, як швидко вдосконалюється ШІ, але той, хто створює, все одно має тестувати й відповідати за результат.

<!-- tested-on-real-phone -->

Кожну функцію TKey перед випуском перевіряє на справжньому телефоні та налагоджує Tuấn Nguyễn; Perplexity AI допомагає писати код і документацію.

## ✨ Додані функції

| Функція | Опис |
|---|---|
| 😀 Емодзі | Емодзі в рядку підказок під час набору слова ("mưa" дає 🌧, "xe hơi" дає 🚗), повна панель емодзі з пошуком і категоріями та «Мої емодзі» для ваших пар слово-емодзі. Можна вибрати початкову сітку Vikey або великі емодзі. |
| 💬 Підказки фраз | Одразу після слова рядок пропонує його разом зі словом, що часто йде далі ("bão" дає "bão táp"); торкніться, щоб додати обидва. TKey запам’ятовує ваші найчастіші слова лише на телефоні й пропускає поля паролів, веб-адрес і пошти. Можна додати власні ідіоми та фрази. |
| 📝 Нотатки | Збереження, закріплення, пошук, сортування, введення кількох нотаток поспіль, попередження при виході без збереження. |
| 📋 Історія буфера обміну | Історія скопійованого для повторного вставлення; конфіденційний вміст (паролі) пропускається. |
| ⚡ Скорочення | Введіть скорочення й натисніть пробіл, щоб замінити його повною фразою (наприклад, `vn` стає "Việt Nam"); є закріплення, пошук, сортування та видалення з підтвердженням. |
| 🎨 Теми та ряд цифр | Десять кольорових тем і «Автоматично» (за світлим або темним режимом), необов’язковий ряд цифр над літерами та необов’язкова шестірня в рядку підказок, що відкриває налаштування TKey одним дотиком. |
| 🚫 Застосунки без TKey | У вибраних застосунках клавіатура вводить рівно те, що ви натискаєте: без Telex, без підказок, без автовиправлення. Добре для Termux чи ігор. |
| 💾 Експорт та імпорт | Резервна копія нотаток, скорочень, вивчених слів, ваших емодзі й ідіом у файл JSON; імпорт об’єднує дані та пропускає дублікати. |
| 🌐 15 мов інтерфейсу | Налаштування, панелі клавіатури та нотатки про збірку відповідають мові, яку ви обрали для TKey. |
| 🔒 Немає дозволу на Інтернет | TKey не запитує в Android дозвіл на доступ до Інтернету, тому нічого з набраного не може залишити пристрій. Нотатки, скорочення та вивчені слова зберігаються лише на телефоні. Перевірити можна в налаштуваннях Android › Застосунки › TKey › Дозволи. |

<p align="center"><img src="docs/images/no-permissions.jpg" width="260" alt="Екран «Дозволи застосунку» в Android для TKey: жодного дозволу не надано і жодного не відхилено."><br><sub>Екран «Дозволи застосунку» в Android для TKey: жодного дозволу не надано і жодного не відхилено.</sub></p>

<!-- tkey-news-1.0.42 -->
## Що нового у версії 1.0.42

Оберіть Telex, VNI або змішаний стиль **Telex + VNI** (обидва одночасно). Рядок на клавіатурі показує активний спосіб введення. Вибір способу в налаштуваннях вмикає в’єтнамський режим, або можна залишити поточний режим EN/VI.

Експериментальна опція **автозакриття знаків** сама закриває iê, ươ та uô (tieng1 дає tiếng). Спробуйте її в кімнаті проб, навіть коли вона вимкнена, і вмикайте, лише якщо сподобається. Якщо ви ще не знаєте Telex чи VNI, почніть з уроків.

## 🆕 Що нового в 1.0.42

🎬 **Відеоогляд**: [Переглянути повний відеоогляд TKey 1.0.42 (MP4, 04:43)](https://github.com/tuannvbg/TKey/releases/download/v1.0.42/G1REC_2026_1227_015903.mp4)

- **Перемикач стилю введення та статус**: Меню для Telex, Simple Telex 1 і 2, VNI, Telex + VNI; адаптивний рядок статусу над клавіатурою.
- **Навчання в'єтнамського набору**: 19 інтерактивних вправ із підказками клавіш, автоматичним відкриттям клавіатури та відновленням стилю при виході.
- **Тестова кімната розумних знаків**: Введення складних дифтонгів (`tiếng`, `người`, `rượu`) без ручних діакритик; швидке перемикання Telex/VNI.
- **Свята та грандіозний феєрверк**: 18 в'єтнамських і світових свят із салютами, золотим сяйвом та привітаннями 15 мовами.
- **Налаштування рядка статусу для кожного свята**: Окремий перемикач рядка стилю набору для кожного свята та сезону.

<p align="center"><img src="docs/images/16-festive-fireworks-2027.jpg" width="260" alt="Святковий салют 2027 у TKey"><br><sub>Грандіозний феєрверк та святкові привітання у TKey.</sub></p>

<table>
<tr>
  <td align="center" width="25%"><img src="docs/images/17-learn-typing.jpg" width="180" alt="Навчання набору"><br><sub>Навчання набору</sub></td>
  <td align="center" width="25%"><img src="docs/images/18-room-trial-telex.jpg" width="180" alt="Тестова кімната (Telex)"><br><sub>Тестова кімната (Telex)</sub></td>
  <td align="center" width="25%"><img src="docs/images/19-room-trial-vni.jpg" width="180" alt="Тестова кімната (VNI)"><br><sub>Тестова кімната (VNI)</sub></td>
  <td align="center" width="25%"><img src="docs/images/20-typing-status-vni.jpg" width="180" alt="Рядок статусу та VNI"><br><sub>Рядок статусу та VNI</sub></td>
</tr>
</table>

## 🆕 Що нового в 1.0.41

- Швидкий калькулятор на панелі підказок із зрозумілими повідомленнями про помилки.
- Інструменти регістру та діакритики для виділеного тексту.
- Окрема мова для кожного застосунку.
- Довгий текст на панелі прокручується вбік, довгі фрази ковзають, додано клітинку NOTE.
- Повзунок «Відчуття набору» і ряд клавіш для програмістів.
- Стиль набору VNI.

<p align="center"><img src="docs/images/15-vni-typing-style.jpg" width="260" alt="Оберіть VNI в розділі «Typing style» поряд із Telex і Simple Telex."><br><sub>Оберіть VNI в розділі «Typing style» поряд із Telex і Simple Telex.</sub></p>

## 📸 Знімки екрана

<table>
<tr><td align="center" width="33%"><img src="docs/images/01-telex.jpg" width="200" alt="Набір Telex"><br><sub>Набір Telex</sub></td><td align="center" width="33%"><img src="docs/images/02-strip-emoji.jpg" width="200" alt="Емодзі в рядку підказок"><br><sub>Емодзі в рядку підказок</sub></td><td align="center" width="33%"><img src="docs/images/03-emoji-panel.jpg" width="200" alt="Панель емодзі"><br><sub>Панель емодзі</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/03b-emoji-large.jpg" width="200" alt="Великі емодзі"><br><sub>Великі емодзі</sub></td><td align="center" width="33%"><img src="docs/images/04-my-emoji.jpg" width="200" alt="Мої емодзі"><br><sub>Мої емодзі</sub></td><td align="center" width="33%"><img src="docs/images/05-notes.jpg" width="200" alt="Нотатки"><br><sub>Нотатки</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/06-clipboard.jpg" width="200" alt="Буфер обміну"><br><sub>Буфер обміну</sub></td><td align="center" width="33%"><img src="docs/images/07-shortcuts.jpg" width="200" alt="Скорочення"><br><sub>Скорочення</sub></td><td align="center" width="33%"><img src="docs/images/08-themes.jpg" width="200" alt="Теми"><br><sub>Теми</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/09-apps-off.jpg" width="200" alt="Застосунки без TKey"><br><sub>Застосунки без TKey</sub></td><td align="center" width="33%"><img src="docs/images/10-phrases.jpg" width="200" alt="Підказки фраз"><br><sub>Підказки фраз</sub></td><td align="center" width="33%"><img src="docs/images/11-about-credits.jpg" width="200" alt="Про застосунок і подяки"><br><sub>Про застосунок і подяки</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/12-one-handed-left.jpg" width="200" alt="Режим однією рукою: Ліворуч"><br><sub>Режим однією рукою: Ліворуч</sub></td><td align="center" width="33%"><img src="docs/images/13-one-handed-right.jpg" width="200" alt="Режим однією рукою: Праворуч"><br><sub>Режим однією рукою: Праворуч</sub></td><td align="center" width="33%"><img src="docs/images/14-settings-keyboard.jpg" width="200" alt="Звук клавіш · Розмір клавіатури · Режим однією рукою"><br><sub>Звук клавіш · Розмір клавіатури · Режим однією рукою</sub></td></tr>
</table>

## 🌐 15 мов інтерфейсу

Оберіть мову TKey в його налаштуваннях.

<table>
<tr><td align="center" width="33%"><a href="README.vi.md"><img src="docs/images/lang-vi.jpg" width="200" alt="Tiếng Việt"></a><br><sub>🇻🇳 <a href="README.vi.md">Tiếng Việt</a></sub></td><td align="center" width="33%"><a href="README.md"><img src="docs/images/lang-en.jpg" width="200" alt="English"></a><br><sub>🇬🇧 <a href="README.md">English</a></sub></td><td align="center" width="33%"><a href="README.zh.md"><img src="docs/images/lang-zh.jpg" width="200" alt="中文"></a><br><sub>🇨🇳 <a href="README.zh.md">中文</a></sub></td></tr>
<tr><td align="center" width="33%"><a href="README.ru.md"><img src="docs/images/lang-ru.jpg" width="200" alt="Русский"></a><br><sub>🇷🇺 <a href="README.ru.md">Русский</a></sub></td><td align="center" width="33%"><a href="README.fr.md"><img src="docs/images/lang-fr.jpg" width="200" alt="Français"></a><br><sub>🇫🇷 <a href="README.fr.md">Français</a></sub></td><td align="center" width="33%"><a href="README.de.md"><img src="docs/images/lang-de.jpg" width="200" alt="Deutsch"></a><br><sub>🇩🇪 <a href="README.de.md">Deutsch</a></sub></td></tr>
<tr><td align="center" width="33%"><a href="README.uk.md"><img src="docs/images/lang-uk.jpg" width="200" alt="Українська"></a><br><sub>🇺🇦 <a href="README.uk.md">Українська</a></sub></td><td align="center" width="33%"><a href="README.cs.md"><img src="docs/images/lang-cs.jpg" width="200" alt="Čeština"></a><br><sub>🇨🇿 <a href="README.cs.md">Čeština</a></sub></td><td align="center" width="33%"><a href="README.ja.md"><img src="docs/images/lang-ja.jpg" width="200" alt="日本語"></a><br><sub>🇯🇵 <a href="README.ja.md">日本語</a></sub></td></tr>
<tr><td align="center" width="33%"><a href="README.ko.md"><img src="docs/images/lang-ko.jpg" width="200" alt="한국어"></a><br><sub>🇰🇷 <a href="README.ko.md">한국어</a></sub></td><td align="center" width="33%"><a href="README.km.md"><img src="docs/images/lang-km.jpg" width="200" alt="ខ្មែរ"></a><br><sub>🇰🇭 <a href="README.km.md">ខ្មែរ</a></sub></td><td align="center" width="33%"><a href="README.lo.md"><img src="docs/images/lang-lo.jpg" width="200" alt="ລາວ"></a><br><sub>🇱🇦 <a href="README.lo.md">ລາວ</a></sub></td></tr>
<tr><td align="center" width="33%"><a href="README.hi.md"><img src="docs/images/lang-hi.jpg" width="200" alt="हिन्दी"></a><br><sub>🇮🇳 <a href="README.hi.md">हिन्दी</a></sub></td><td align="center" width="33%"><a href="README.ta.md"><img src="docs/images/lang-ta.jpg" width="200" alt="தமிழ்"></a><br><sub>🇮🇳 <a href="README.ta.md">தமிழ்</a></sub></td><td align="center" width="33%"><a href="README.be.md"><img src="docs/images/lang-be.jpg" width="200" alt="Беларуская"></a><br><sub>🇧🇾 <a href="README.be.md">Беларуская</a></sub></td></tr>
</table>

## 🔄 Автоперемикання англійська/в’єтнамська

Перемикач **Автоперемикання** в налаштуваннях керує всією автоматичною зміною мови під час набору:

- **Увімкнено:** клавіатура перемикається на англійську, коли ви вводите англійське слово (наприклад, `ww` і пробіл), і повертається, коли потрібно. **Пауза 5 секунд** тимчасово зупиняє це після того, як ви змінили мову вручну.
- **Вимкнено:** клавіатура **ніколи** не змінює мову сама. Пункт «Пауза» затемнений, бо більше нічого не робить. У стандартному Telex `ww` дає одну літеру "w" (введіть `www`, щоб отримати "ww").
- **Англійська для веб і пошти** — окреме налаштування: якщо ввімкнено, поля веб-адреси та пошти завжди використовують англійську незалежно від перемикача автоперемикання.

## 📱 Платформи

- **Android:** у розробці та перевіряється в реальному використанні.
- **iOS і macOS:** відповідні теки в репозиторії — код, успадкований від Vikey, його **TKey не змінював і не перевіряв**. У мене немає Mac чи Linux, тож я спробую на iPhone друзів, коли зможу. Усім, хто має пристрій і хоче допомогти, буду дуже вдячний.

## 📥 Завантаження та встановлення

Завантажте APK із розділу Assets останнього релізу на сторінці [Releases](../../releases). Після встановлення відкрийте «Налаштування» телефона, увімкніть клавіатуру TKey і виберіть її поточною.

## 🛡️ Попередження Play Protect

TKey ще немає в Google Play, тому під час першого встановлення Google Play Protect може показати екрани нижче. Для нового застосунку, якого Play Protect ще не бачив, це нормально:

1. **Перевірити застосунок** («App scan recommended» на знімку): Play Protect пропонує надіслати APK до Google для перевірки безпеки. Торкніться **Перевірити застосунок**.
2. **Цей застосунок виглядає безпечним** («This app looks safe» на знімку): після перевірки торкніться **Установити**.

<p>
<img src="docs/images/play-protect-scan.jpg" width="260" alt="Play Protect пропонує перевірити TKey">
<img src="docs/images/play-protect-safe.jpg" width="260" alt="Play Protect: цей застосунок виглядає безпечним">
</p>

Ви також можете перевірити самі: вихідний код відкритий у цьому репозиторії, APK у Releases збирає з нього GitHub Actions, і кожен підписаний ключем, SHA-256 якого вказано нижче.

## 🐞 Відгуки та повідомлення про помилки

Створіть [Issue](../../issues/new) на GitHub (потрібен обліковий запис GitHub). Вкажіть версію (внизу екрана налаштувань TKey) і кроки відтворення.

## 🙏 Подяки та ліцензія

- Vikey — розроблений і створений Tony Dinh.
- OpenKey — Tuyen Mai.
- TKey — незалежна гілка Tuấn Nguyễn (@tuannvbg): розробка для Android, нові функції створені методом vibe-coding разом із Perplexity AI.
- Вихідний код поширюється за ліцензією **GPL-3.0**; TKey також випускається за GPL-3.0. Див. файл `LICENSE`.
- Гінді, тамільську та білоруську додано з вдячністю засновникам Perplexity AI (Aravind Srinivas, Denis Yarats, Johnny Ho та Andy Konwinski), чиє коріння пов’язане з Індією та Білоруссю.

## 🔐 Офіційний підпис

Усі APK TKey, опубліковані в GitHub Releases, підписані одним і тим самим ключем.

SHA-256: `60:EF:A6:9B:33:24:9F:DD:69:11:46:2B:F9:50:E9:AD:5B:92:EE:46:5E:91:65:A6:0B:6F:58:33:92:78:7E:A2`
