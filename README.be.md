# TKey

[🇻🇳 Tiếng Việt](README.vi.md) · [🇬🇧 English](README.md) · [🇨🇳 中文](README.zh.md) · [🇷🇺 Русский](README.ru.md) · [🇫🇷 Français](README.fr.md) · [🇩🇪 Deutsch](README.de.md) · [🇺🇦 Українська](README.uk.md) · [🇨🇿 Čeština](README.cs.md) · [🇯🇵 日本語](README.ja.md) · [🇰🇷 한국어](README.ko.md) · [🇰🇭 ខ្មែរ](README.km.md) · [🇱🇦 ລາວ](README.lo.md) · [🇮🇳 हिन्दी](README.hi.md) · [🇮🇳 தமிழ்](README.ta.md) · 🇧🇾 **Беларуская**

> 🪟 У Windows сцягі могуць паказвацца літарамі (VN, GB). Выпраўце гэта з дапамогай [Flag Emoji for Windows Pro](https://github.com/tuannvbg/flag-emoji-for-windows-pro).

**TKey** — в'етнамская клавіятура для Android, незалежная галіна Tuấn Nguyễn ([@tuannvbg](https://github.com/tuannvbg)) на аснове [Vikey](https://vikey.app) ад Tony Dinh, якая, у сваю чаргу, паходзіць ад OpenKey ад Tuyen Mai.

Аснову дала каманда Vikey і OpenKey: рухавік уводу, падказкі слоў, моўныя мадэлі, клавіятура эмодзі, раскладкі пад поле ўводу і кут VI/EN. У снежні 2026 года каманда завяршыла зверку з версіяй для iOS: мадэлі падказак, геаметрыю і колеры клавіятуры, сетку эмодзі і праверку в'етнамскага правапісу.

TKey пачынаецца 20 снежня 2026 года. Першы патч паводзін забараніў пераключэнне на в'етнамскую пры выключаным пераключальніку; з таго часу дададзены нататкі, скарачэнні, вывучэнне слоў, каляровыя тэмы, VNI побач з Telex, урокі набору, эфекты святаў і інтэрфейс на 15 мовах, з захаваннем хуткага і лёгкага рухавіка Vikey.

<p align="center"><img src="docs/images/02-strip-emoji.jpg" width="300" alt="TKey"></p>

<p align="center">
  <img src="readme_images/style-1-en-telex.jpg" width="180" alt="English Telex">
  <img src="readme_images/style-2-menu.jpg" width="180" alt="Menu">
  <img src="readme_images/style-3-vni-switches-to-vi.jpg" width="180" alt="VNI switches to Vietnamese">
  <img src="readme_images/style-4-typing-vietnamese.jpg" width="180" alt="Typing Vietnamese">
</p>


✨ Што дадае TKey

- Telex, VNI і Telex + VNI, а таксама аўта-націск
- Падказкі слоў, фраз і ідыём; вывучэнне вашых слоў
- 10 каляровых тэм, рад лічбаў, рэжым адной рукі, 5 памераў клавіятуры
- Нататкі, гісторыя буфера абмену і скарачэнні з {date} {time} {clip}
- Клавіятура эмодзі, візуалізацыя набору і эфекты святаў па месяцавым календары
- Урокі в'етнамскага набору і інтэрфейс на 15 мовах

## 🤝 TKey і Vikey

- **Vikey** распрацаваны і створаны Tony Dinh на аснове праекта з адкрытым кодам **OpenKey** ад Tuyen Mai.
- **TKey** — незалежная галіна Tuấn Nguyễn на аснове Vikey: версію для Android распрацоўвае Tuấn Nguyễn, а новыя функцыі створаны метадам vibe-coding разам з Perplexity AI.
- TKey не звязаны з аўтарамі Vikey і не замяняе Vikey. Абедзве праграмы можна ўсталяваць побач (TKey мае ўласны ідэнтыфікатар праграмы `io.github.tuannvbg.tkey`).
- Калі вам патрэбна арыгінальная праграма, карыстайцеся Vikey на [vikey.app](https://vikey.app).

<!-- who-did-what -->

### Хто што зрабіў

Гэта можна праверыць у гісторыі git: апошні каміт Vikey перад пачаткам TKey — `ccfce22`; усё пасля яго належыць TKey.

**Атрымана ад Vikey**

- Рухавік уводу з Telex і Simple Telex
- Аўтапераключэнне англійская/в’етнамская і «англійская для вэб-палёў і e-mail»
- Праверка правапісу, вяртанне клавішы пры няправільным слове, новая расстаноўка тонаў (hoà/hòa)
- Падказкі слоў, аўтавыпраўленне, аўтаматычныя вялікія літары
- Вібрацыя пры наборы і кропка двайным прабелам
- Апрацоўка teencode, кода і слэнгу; панэль эмодзі з двухмоўным пошукам

**Дададзена ў TKey**

- Нататкі, гісторыя буфера абмену, тэкставыя скарачэнні
- Эмодзі ў радку падказак, падказкі фраз, вывучаныя словы, калькулятар, інструмент рэгістра і дыякрытыкі
- Стылі VNI і змешаны, навучанне набору, пакой для спроб, аўтаматычны цыркумфлекс (эксперыментальна)
- Тэмы, рад лічбаў, рад для распрацоўшчыкаў, памер клавіш, рэжым адной рукі
- Клавіша каля прабелу (у Vikey была толькі «змяніць клавіятуру»; TKey дадае кропку, налады TKey, нататкі), гукі клавіш і адчуванне набору
- Эфекты набору, сезонныя эфекты, святы і феерверкі
- Праграмы, дзе TKey выключаны, мова для кожнай праграмы, экспарт і імпарт JSON
- 15 моў інтэрфейсу, без дазволу на Інтэрнэт

## 💡 Навошта патрэбны TKey

Я кожны дзень карыстаюся Vikey і хацеў мець на клавіятуры яшчэ некалькі рэчаў: хуткія нататкі, прагляд толькі што скапіяванага, тэкставыя ярлыкі для частых фраз і падказкі эмодзі. TKey створаны менавіта для гэтых патрэб.

## 🤖 Зроблена метадам vibe-coding

TKey створаны метадам vibe-coding: былы прафесійны праграміст, які толькі знаёміцца з Kotlin, апісваў ідэі і логіку, тэставаў на сапраўднай прыладзе і наладжваў, а код пісаў [Perplexity AI](https://www.perplexity.ai) на аснове Vikey ад Tony Dinh. Раю ўсім паспрабаваць vibe-coding, бо ён паказвае, як хутка ўдасканальваецца ШІ, але той, хто стварае, усё роўна павінен тэставаць і адказваць за вынік.

<!-- tested-on-real-phone -->

Кожную функцыю TKey перад выпускам правярае на сапраўдным тэлефоне і адладжвае Tuấn Nguyễn; Perplexity AI дапамагае пісаць код і дакументацыю.

## ✨ Дададзеныя функцыі

| Функцыя | Апісанне |
|---|---|
| 😀 Эмодзі | Эмодзі ў стужцы падказак падчас набору слова ("mưa" дае 🌧, "xe hơi" дае 🚗), поўная панэль эмодзі з пошукам і катэгорыямі і «Мае эмодзі» для вашых пар слова-эмодзі. Можна выбраць зыходную сетку Vikey або буйныя эмодзі. |
| 💬 Падказкі фраз | Адразу пасля слова стужка прапануе яго разам са словам, што часта ідзе следам ("bão" дае "bão táp"); націсніце, каб дадаць абодва. TKey запамінае вашы найчасцейшыя словы толькі на тэлефоне і прапускае палі пароляў, вэб-адрасоў і пошты. Можна дадаць уласныя ідыёмы і фразы. |
| 📝 Нататкі | Захаванне, замацаванне, пошук, сартаванне, увод некалькіх нататак запар, папярэджанне пры выхадзе без захавання. |
| 📋 Гісторыя буфера абмену | Гісторыя скапіяванага для паўторнай устаўкі; канфідэнцыйнае змесціва (паролі) прапускаецца. |
| ⚡ Ярлыкі | Набярыце скарачэнне і націсніце прабел, каб замяніць яго поўнай фразай (напрыклад, `vn` становіцца "Việt Nam"); ёсць замацаванне, пошук, сартаванне і выдаленне з пацвярджэннем. |
| 🎨 Тэмы і рад лічбаў | Дзесяць каляровых тэм і «Аўтаматычная» (па светлым або цёмным рэжыме), неабавязковы рад лічбаў над літарамі і неабавязковая шасцярня на стужцы, што адкрывае налады TKey адным націскам. |
| 🚫 Праграмы без TKey | У абраных праграмах клавіятура набірае роўна тое, што вы націскаеце: без Telex, без падказак, без аўтавыпраўлення. Добра для Termux або гульняў. |
| 💾 Экспарт і імпарт | Рэзервовая копія нататак, ярлыкоў, вывучаных слоў, вашых эмодзі і ідыём у файл JSON; імпарт аб’ядноўвае і прапускае паўторы. |
| 🌐 15 моў інтэрфейсу | Налады, панэлі клавіятуры і нататкі пра зборку адпавядаюць мове, якую вы абралі для TKey. |
| 🔒 Няма дазволу на Інтэрнэт | TKey не просіць у Android дазволу на доступ да Інтэрнэту, таму нічога з набранага не можа пакінуць прыладу. Нататкі, скарачэнні і вывучаныя словы захоўваюцца толькі на тэлефоне. Праверыць можна ў наладах Android › Праграмы › TKey › Дазволы. |

<p align="center"><img src="docs/images/no-permissions.jpg" width="260" alt="Экран «Дазволы праграмы» ў Android для TKey: ніводнага дазволу не выдана і ніводнага не адхілена."><br><sub>Экран «Дазволы праграмы» ў Android для TKey: ніводнага дазволу не выдана і ніводнага не адхілена.</sub></p>

<!-- tkey-news-1.0.42 -->
## Што новага ў версіі 1.0.42

Выберыце Telex, VNI або змешаны стыль **Telex + VNI** (абодва адначасова). Радок на клавіятуры паказвае актыўны спосаб уводу. Выбар спосабу ў наладах уключае в’етнамскі рэжым, або можна пакінуць бягучы рэжым EN/VI.

Эксперыментальная опцыя **аўтазакрыццё знакаў** сама закрывае iê, ươ і uô (tieng1 дае tiếng). Паспрабуйце яе ў пакоі спроб, нават калі яна выключана, і ўключайце, толькі калі спадабаецца. Калі вы яшчэ не ведаеце Telex або VNI, пачніце з урокаў.

## 🆕 Што новага ў 1.0.42

🎬 **Відэаагляд**: [Глядзець поўнае відэа магчымасцей TKey 1.0.42 (MP4, 04:43)](https://github.com/tuannvbg/TKey/releases/download/v1.0.42/G1REC_2026_1227_015903.mp4)

- **Пераключальнік стылю ўводу і статус**: Хуткае меню для Telex, Simple Telex 1 і 2, VNI, Telex + VNI; адаптыўны радок статусу над клавіятурай.
- **Навучанне в'етнамскаму набору**: 19 інтэрактыўных практыкаванняў з падказкамі клавіш, аўтаадкрыццём клавіятуры і аднаўленнем стылю пры выхадзе.
- **Пробны пакой разумных знакаў**: Набор складаных дыфтонгаў (`tiếng`, `người`, `rượu`) без ручных знакаў; імгненнае пераключэнне паміж Telex і VNI.
- **Святы і грандыёзны феерверк**: 18 святаў з яркімі салютамі, залатым ззяннем і віншаваннямі на 15 мовах.
- **Налада радка статусу для святаў**: Асобны пераключальнік радка стылю набору для кожнага свята і сезона.

<p align="center"><img src="docs/images/16-festive-fireworks-2027.jpg" width="260" alt="Эфект святочнага салюту 2027 у TKey"><br><sub>Грандыёзны феерверк і святочныя віншаванні ў TKey.</sub></p>

<table>
<tr>
  <td align="center" width="25%"><img src="docs/images/17-learn-typing.jpg" width="180" alt="Навучанне набору"><br><sub>Навучанне набору</sub></td>
  <td align="center" width="25%"><img src="docs/images/18-room-trial-telex.jpg" width="180" alt="Пробны пакой (Telex)"><br><sub>Пробны пакой (Telex)</sub></td>
  <td align="center" width="25%"><img src="docs/images/19-room-trial-vni.jpg" width="180" alt="Пробны пакой (VNI)"><br><sub>Пробны пакой (VNI)</sub></td>
  <td align="center" width="25%"><img src="docs/images/20-typing-status-vni.jpg" width="180" alt="Радок статусу і VNI"><br><sub>Радок статусу і VNI</sub></td>
</tr>
</table>

## 🆕 Што новага ў 1.0.41

- Хуткі калькулятар на панэлі падказак з зразумелымі паведамленнямі пра памылкі.
- Інструменты рэгістра і дыякрытыкі для вылучанага тэксту.
- Асобная мова для кожнай праграмы.
- Доўгі тэкст на панэлі пракручваецца ўбок, доўгія фразы слізгаюць, дададзена вочка NOTE.
- Паўзунок «Адчуванне набору» і шэраг клавіш для праграмістаў.
- Стыль набору VNI.

<p align="center"><img src="docs/images/15-vni-typing-style.jpg" width="260" alt="Абярыце VNI у раздзеле «Typing style» побач з Telex і Simple Telex."><br><sub>Абярыце VNI у раздзеле «Typing style» побач з Telex і Simple Telex.</sub></p>

## 📸 Здымкі экрана

<table>
<tr><td align="center" width="33%"><img src="docs/images/01-telex.jpg" width="200" alt="Набор Telex"><br><sub>Набор Telex</sub></td><td align="center" width="33%"><img src="docs/images/02-strip-emoji.jpg" width="200" alt="Эмодзі ў стужцы падказак"><br><sub>Эмодзі ў стужцы падказак</sub></td><td align="center" width="33%"><img src="docs/images/03-emoji-panel.jpg" width="200" alt="Панэль эмодзі"><br><sub>Панэль эмодзі</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/03b-emoji-large.jpg" width="200" alt="Буйныя эмодзі"><br><sub>Буйныя эмодзі</sub></td><td align="center" width="33%"><img src="docs/images/04-my-emoji.jpg" width="200" alt="Мае эмодзі"><br><sub>Мае эмодзі</sub></td><td align="center" width="33%"><img src="docs/images/05-notes.jpg" width="200" alt="Нататкі"><br><sub>Нататкі</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/06-clipboard.jpg" width="200" alt="Буфер абмену"><br><sub>Буфер абмену</sub></td><td align="center" width="33%"><img src="docs/images/07-shortcuts.jpg" width="200" alt="Ярлыкі"><br><sub>Ярлыкі</sub></td><td align="center" width="33%"><img src="docs/images/08-themes.jpg" width="200" alt="Тэмы"><br><sub>Тэмы</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/09-apps-off.jpg" width="200" alt="Праграмы без TKey"><br><sub>Праграмы без TKey</sub></td><td align="center" width="33%"><img src="docs/images/10-phrases.jpg" width="200" alt="Падказкі фраз"><br><sub>Падказкі фраз</sub></td><td align="center" width="33%"><img src="docs/images/11-about-credits.jpg" width="200" alt="Пра праграму і падзякі"><br><sub>Пра праграму і падзякі</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/12-one-handed-left.jpg" width="200" alt="Рэжым адной рукі: Злева"><br><sub>Рэжым адной рукі: Злева</sub></td><td align="center" width="33%"><img src="docs/images/13-one-handed-right.jpg" width="200" alt="Рэжым адной рукі: Справа"><br><sub>Рэжым адной рукі: Справа</sub></td><td align="center" width="33%"><img src="docs/images/14-settings-keyboard.jpg" width="200" alt="Гук клавіш · Памер клавіятуры · Рэжым адной рукі"><br><sub>Гук клавіш · Памер клавіятуры · Рэжым адной рукі</sub></td></tr>
</table>

## 🌐 15 моў інтэрфейсу

Выберыце мову TKey у яго наладах.

<table>
<tr><td align="center" width="33%"><a href="README.vi.md"><img src="docs/images/lang-vi.jpg" width="200" alt="Tiếng Việt"></a><br><sub>🇻🇳 <a href="README.vi.md">Tiếng Việt</a></sub></td><td align="center" width="33%"><a href="README.md"><img src="docs/images/lang-en.jpg" width="200" alt="English"></a><br><sub>🇬🇧 <a href="README.md">English</a></sub></td><td align="center" width="33%"><a href="README.zh.md"><img src="docs/images/lang-zh.jpg" width="200" alt="中文"></a><br><sub>🇨🇳 <a href="README.zh.md">中文</a></sub></td></tr>
<tr><td align="center" width="33%"><a href="README.ru.md"><img src="docs/images/lang-ru.jpg" width="200" alt="Русский"></a><br><sub>🇷🇺 <a href="README.ru.md">Русский</a></sub></td><td align="center" width="33%"><a href="README.fr.md"><img src="docs/images/lang-fr.jpg" width="200" alt="Français"></a><br><sub>🇫🇷 <a href="README.fr.md">Français</a></sub></td><td align="center" width="33%"><a href="README.de.md"><img src="docs/images/lang-de.jpg" width="200" alt="Deutsch"></a><br><sub>🇩🇪 <a href="README.de.md">Deutsch</a></sub></td></tr>
<tr><td align="center" width="33%"><a href="README.uk.md"><img src="docs/images/lang-uk.jpg" width="200" alt="Українська"></a><br><sub>🇺🇦 <a href="README.uk.md">Українська</a></sub></td><td align="center" width="33%"><a href="README.cs.md"><img src="docs/images/lang-cs.jpg" width="200" alt="Čeština"></a><br><sub>🇨🇿 <a href="README.cs.md">Čeština</a></sub></td><td align="center" width="33%"><a href="README.ja.md"><img src="docs/images/lang-ja.jpg" width="200" alt="日本語"></a><br><sub>🇯🇵 <a href="README.ja.md">日本語</a></sub></td></tr>
<tr><td align="center" width="33%"><a href="README.ko.md"><img src="docs/images/lang-ko.jpg" width="200" alt="한국어"></a><br><sub>🇰🇷 <a href="README.ko.md">한국어</a></sub></td><td align="center" width="33%"><a href="README.km.md"><img src="docs/images/lang-km.jpg" width="200" alt="ខ្មែរ"></a><br><sub>🇰🇭 <a href="README.km.md">ខ្មែរ</a></sub></td><td align="center" width="33%"><a href="README.lo.md"><img src="docs/images/lang-lo.jpg" width="200" alt="ລາວ"></a><br><sub>🇱🇦 <a href="README.lo.md">ລາວ</a></sub></td></tr>
<tr><td align="center" width="33%"><a href="README.hi.md"><img src="docs/images/lang-hi.jpg" width="200" alt="हिन्दी"></a><br><sub>🇮🇳 <a href="README.hi.md">हिन्दी</a></sub></td><td align="center" width="33%"><a href="README.ta.md"><img src="docs/images/lang-ta.jpg" width="200" alt="தமிழ்"></a><br><sub>🇮🇳 <a href="README.ta.md">தமிழ்</a></sub></td><td align="center" width="33%"><a href="README.be.md"><img src="docs/images/lang-be.jpg" width="200" alt="Беларуская"></a><br><sub>🇧🇾 <a href="README.be.md">Беларуская</a></sub></td></tr>
</table>

## 🔄 Аўтапераключэнне англійская/в’етнамская

Пераключальнік **Аўтапераключэнне** ў наладах кіруе ўсёй аўтаматычнай зменай мовы падчас набору:

- **Укл.:** клавіятура пераключаецца на англійскую, калі вы набіраеце англійскае слова (напрыклад, `ww` і прабел), і вяртаецца, калі трэба. **Паўза 5 секунд** часова спыняе гэта пасля таго, як вы змянілі мову ўручную.
- **Выкл.:** клавіятура **ніколі** не змяняе мову сама. Пункт «Паўза» зацемнены, бо больш нічога не робіць. У стандартным Telex `ww` дае адну літару "w" (набярыце `www`, каб атрымаць "ww").
- **Англійская для вэб і пошты** — асобная налада: калі ўключана, палі вэб-адраса і пошты заўсёды выкарыстоўваюць англійскую незалежна ад пераключальніка аўтапераключэння.

## 📱 Платформы

- **Android:** у распрацоўцы і правяраецца ў рэальным выкарыстанні.
- **iOS і macOS:** адпаведныя папкі ў рэпазіторыі — код, атрыманы ад Vikey, які **TKey не змяняў і не правяраў**. У мяне няма Mac або Linux, таму я паспрабую на iPhone сяброў, калі змагу. Усім, хто мае прыладу і хоча дапамагчы, буду вельмі рады.

## 📥 Спампаваць і ўсталяваць

Спампуйце APK з раздзела Assets апошняга рэлізу на старонцы [Releases](../../releases). Пасля ўсталёўкі адкрыйце «Налады» тэлефона, уключыце клавіятуру TKey і выберыце яе бягучай.

## 🛡️ Папярэджанні Play Protect

TKey яшчэ няма ў Google Play, таму пры першай устаноўцы Google Play Protect можа паказаць экраны ніжэй. Для новай праграмы, якой Play Protect яшчэ не бачыў, гэта нармальна:

1. **Праверыць праграму** («App scan recommended» на здымку): Play Protect прапануе адправіць APK у Google на праверку бяспекі. Націсніце **Праверыць праграму**.
2. **Праграма выглядае бяспечнай** («This app looks safe» на здымку): пасля праверкі націсніце **Усталяваць**.

<p>
<img src="docs/images/play-protect-scan.jpg" width="260" alt="Play Protect прапануе праверыць TKey">
<img src="docs/images/play-protect-safe.jpg" width="260" alt="Play Protect: праграма выглядае бяспечнай">
</p>

Вы таксама можаце праверыць самі: зыходны код адкрыты ў гэтым рэпазіторыі, APK у Releases збірае з яго GitHub Actions, і кожны падпісаны ключом, SHA-256 якога паказаны ніжэй.

## 🐞 Водгукі і паведамленні пра памылкі

Стварыце [Issue](../../issues/new) на GitHub (патрэбны ўліковы запіс GitHub). Пазначце версію (унізе экрана налад TKey) і крокі для паўтарэння.

## 🙏 Падзякі і ліцэнзія

- Vikey — распрацаваны і створаны Tony Dinh.
- OpenKey — Tuyen Mai.
- TKey — незалежная галіна Tuấn Nguyễn (@tuannvbg): распрацоўка для Android, новыя функцыі створаны метадам vibe-coding разам з Perplexity AI.
- Зыходны код распаўсюджваецца па ліцэнзіі **GPL-3.0**; TKey таксама выпускаецца па GPL-3.0. Гл. файл `LICENSE`.
- Хіндзі, тамільская і беларуская дададзены з удзячнасцю заснавальнікам Perplexity AI (Aravind Srinivas, Denis Yarats, Johnny Ho і Andy Konwinski), чыё карэнне звязана з Індыяй і Беларуссю.

## 🔐 Афіцыйны подпіс

Усе APK TKey, апублікаваныя ў GitHub Releases, падпісаны адным і тым жа ключом.

SHA-256: `60:EF:A6:9B:33:24:9F:DD:69:11:46:2B:F9:50:E9:AD:5B:92:EE:46:5E:91:65:A6:0B:6F:58:33:92:78:7E:A2`
