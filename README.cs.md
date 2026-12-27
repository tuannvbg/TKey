# TKey

[🇻🇳 Tiếng Việt](README.vi.md) · [🇬🇧 English](README.md) · [🇨🇳 中文](README.zh.md) · [🇷🇺 Русский](README.ru.md) · [🇫🇷 Français](README.fr.md) · [🇩🇪 Deutsch](README.de.md) · [🇺🇦 Українська](README.uk.md) · 🇨🇿 **Čeština** · [🇯🇵 日本語](README.ja.md) · [🇰🇷 한국어](README.ko.md) · [🇰🇭 ខ្មែរ](README.km.md) · [🇱🇦 ລາວ](README.lo.md) · [🇮🇳 हिन्दी](README.hi.md) · [🇮🇳 தமிழ்](README.ta.md) · [🇧🇾 Беларуская](README.be.md)

> 🪟 Ve Windows se vlajky mohou zobrazit jako písmena (VN, GB). Opravte to pomocí [Flag Emoji for Windows Pro](https://github.com/tuannvbg/flag-emoji-for-windows-pro).

**TKey** je vietnamská klávesnice pro Android, nezávislá větev Tuấn Nguyễn ([@tuannvbg](https://github.com/tuannvbg)) postavená na [Vikey](https://vikey.app) od Tony Dinh, která sama vychází z OpenKey od Tuyen Mai.

Základ dal tým Vikey a OpenKey: psací engine, návrhy slov, jazykové modely, klávesnice emoji, rozvržení podle pole a roh VI/EN. V prosinci 2026 tým dokončil srovnání s iOS: modely návrhů, geometrii a barvy klávesnice, mřížku emoji a kontrolu vietnamského pravopisu.

TKey začíná 20. prosince 2026. První oprava chování zabránila přepnutí do vietnamštiny při vypnutém přepínači; od té doby přibyly poznámky, zkratky, učení slov, barevná schémata, VNI vedle Telexu, kurzy psaní, efekty svátků a rozhraní v 15 jazycích, se zachováním rychlého a lehkého enginu Vikey.

<p align="center"><img src="docs/images/02-strip-emoji.jpg" width="300" alt="TKey"></p>

<p align="center">
  <img src="readme_images/style-1-en-telex.jpg" width="180" alt="English Telex">
  <img src="readme_images/style-2-menu.jpg" width="180" alt="Menu">
  <img src="readme_images/style-3-vni-switches-to-vi.jpg" width="180" alt="VNI switches to Vietnamese">
  <img src="readme_images/style-4-typing-vietnamese.jpg" width="180" alt="Typing Vietnamese">
</p>


✨ Co TKey přidává

- Telex, VNI a Telex + VNI, volitelně automatické diakritiky
- Návrhy slov, frází a idiomů; učí se vaše slova
- 10 barevných motivů, řada číslic, režim jedné ruky, 5 velikostí klávesnice
- Poznámky, historie schránky a zkratky s {date} {time} {clip}
- Klávesnice emoji, vizualizace psaní a efekty svátků podle lunárního kalendáře
- Kurzy psaní vietnamštiny a rozhraní v 15 jazycích

## 🤝 TKey a Vikey

- **Vikey** navrhl a vytvořil Tony Dinh na základě open-source projektu **OpenKey** od Tuyen Mai.
- **TKey** je nezávislá větev autora Tuấn Nguyễn postavená na Vikey: vývoj pro Android provádí Tuấn Nguyễn a nové funkce vznikly metodou vibe-coding spolu s Perplexity AI.
- TKey není nijak spojen s autory Vikey a Vikey nenahrazuje. Obě aplikace lze nainstalovat vedle sebe (TKey má vlastní ID aplikace `io.github.tuannvbg.tkey`).
- Pokud chcete původní aplikaci, použijte Vikey na [vikey.app](https://vikey.app).

<!-- who-did-what -->

### Kdo co udělal

Ověřit to můžete v historii gitu: poslední commit Vikey před začátkem TKey je `ccfce22`; vše po něm je TKey.

**Zděděno z Vikey**

- Vstupní jádro s Telex a Simple Telex
- Automatické přepínání angličtina/vietnamština a „angličtina pro web a e-mail“
- Kontrola pravopisu, vrácení klávesy při neplatném slovu, moderní umístění tónů (hoà/hòa)
- Návrhy slov, automatické opravy, automatická velká písmena
- Haptická odezva a tečka dvojitou mezerou
- Zpracování teencode, kódu a slangu; panel emoji s dvojjazyčným hledáním

**Přidáno v TKey**

- Poznámky, historie schránky, textové zkratky
- Emoji v liště návrhů, návrhy frází, naučená slova, kalkulačka, nástroj pro velikost písmen a diakritiku
- Styly psaní VNI a smíšený, lekce psaní, zkušebna, automatická stříška (experimentální)
- Motivy, číselná řada, řada pro vývojáře, velikost kláves, režim jedné ruky
- Klávesa vedle mezerníku (Vikey měl jen „přepnout klávesnici“; TKey přidává tečku, nastavení TKey, poznámky), zvuky kláves a pocit z psaní
- Efekty psaní, sezónní efekty, svátky a ohňostroje
- Aplikace, kde je TKey vypnutý, jazyk pro každou aplikaci, export a import JSON
- 15 jazyků rozhraní, žádné oprávnění k internetu

## 💡 Proč TKey

Vikey používám každý den a chtěl jsem na klávesnici několik věcí navíc: rychlé poznámky, pohled na to, co jsem právě zkopíroval, zkratky pro často psané fráze a návrhy emoji. TKey vznikl přesně pro tyto potřeby.

## 🤖 Vytvořeno metodou vibe-coding

TKey vznikl metodou vibe-coding: bývalý profesionální programátor, nováček v Kotlinu, popsal nápady a logiku, testoval na skutečném zařízení a ladil, zatímco kód psala [Perplexity AI](https://www.perplexity.ai) na základě Vikey od Tony Dinh. Doporučuji každému vibe-coding vyzkoušet, protože ukazuje, jak se AI zlepšuje, ale ten, kdo aplikaci tvoří, ji musí testovat a odpovídat za výsledek.

<!-- tested-on-real-phone -->

Každou funkci TKey před vydáním testuje na skutečném telefonu a ladí Tuấn Nguyễn; Perplexity AI pomáhá psát kód a dokumentaci.

## ✨ Přidané funkce

| Funkce | Popis |
|---|---|
| 😀 Emoji | Emoji navržená v liště při psaní slova ("mưa" dá 🌧, "xe hơi" dá 🚗), úplný panel emoji s vyhledáváním a kategoriemi a „Moje emoji“ pro vlastní dvojice slovo-emoji. Na výběr je původní mřížka Vikey nebo velká emoji. |
| 💬 Návrhy frází | Hned po slově lišta nabídne slovo spolu s tím, které často následuje ("bão" dá "bão táp"); klepnutím přidáte obě. TKey se učí nejčastější slova jen ve vašem telefonu a přeskakuje pole hesel, webu a e-mailu. Můžete přidat vlastní rčení a fráze. |
| 📝 Poznámky | Ukládání, připnutí, hledání, řazení, zadání více poznámek za sebou, upozornění při odchodu bez uložení. |
| 📋 Historie schránky | Historie zkopírovaného k opětovnému vložení; citlivý obsah (hesla) se přeskakuje. |
| ⚡ Zkratky | Napište zkratku a stiskněte mezerník, aby se nahradila celou frází (například `vn` se změní na "Việt Nam"); s připnutím, hledáním, řazením a mazáním s potvrzením. |
| 🎨 Motivy a číselná řada | Deset barevných motivů a Automatický (podle světlého nebo tmavého režimu), volitelná číselná řada nad písmeny a volitelné ozubené kolo v liště, které jedním klepnutím otevře nastavení TKey. |
| 🚫 Aplikace bez TKey | V aplikacích, které vyberete, klávesnice píše přesně to, co stisknete: bez Telexu, bez návrhů, bez automatických oprav. Hodí se pro Termux nebo hry. |
| 💾 Export a import | Zálohujte poznámky, zkratky, naučená slova, svá emoji a rčení do souboru JSON; import data sloučí a přeskočí duplicity. |
| 🌐 15 jazyků rozhraní | Nastavení, panely klávesnice a poznámky k sestavení se řídí jazykem, který pro TKey vyberete. |
| 🔒 Žádné oprávnění k internetu | TKey si od Androidu nežádá oprávnění k internetu, takže nic z toho, co píšete, nemůže opustit zařízení. Poznámky, zkratky i naučená slova zůstávají jen v telefonu. Ověřit to můžete v Nastavení Androidu › Aplikace › TKey › Oprávnění. |

<p align="center"><img src="docs/images/no-permissions.jpg" width="260" alt="Obrazovka Android „Oprávnění aplikace“ pro TKey: žádné povolené ani zamítnuté oprávnění."><br><sub>Obrazovka Android „Oprávnění aplikace“ pro TKey: žádné povolené ani zamítnuté oprávnění.</sub></p>

<!-- tkey-news-1.0.42 -->
## Novinky ve verzi 1.0.42

Vyberte Telex, VNI nebo smíšený styl **Telex + VNI** (oba najednou). Řádek na klávesnici ukazuje aktivní metodu. Výběr metody v nastavení přepne na vietnamštinu, nebo můžete ponechat stávající režim EN/VI.

Experimentální volba **automatické uzavírání značek** sama uzavře iê, ươ a uô (tieng1 dá tiếng). Vyzkoušejte ji ve zkušební místnosti, i když je vypnutá, a zapněte ji, jen pokud se vám bude líbit. Pokud Telex nebo VNI ještě neznáte, začněte lekcemi.

## 🆕 Co je nového v 1.0.42

🎬 **Ukázkové video**: [Přehrát kompletní představení TKey 1.0.42 (MP4, 04:43)](https://github.com/tuannvbg/TKey/releases/download/v1.0.42/G1REC_2026_1227_015903.mp4)

- **Přepínač stylu psaní a adaptivní stav**: Rychlé menu pro Telex, Simple Telex 1 a 2, VNI a Telex + VNI; adaptivní stavový řádek nad klávesnicí.
- **Výuka psaní vietnamštiny**: 19 interaktivních lekcí s nápovědou kláves, automatickým otevřením klávesnice a obnovením původního stylu při odchodu.
- **Zkušební místnost automatických diakritik**: Psaní složitých dvojhlásek (`tiếng`, `người`, `rượu`) bez ručních stříšek; okamžité přepínání mezi Telex a VNI.
- **Svátky a velkolepý ohňostroj**: 18 svátků s ohňostrojem, zlatým písmem a přáními v 15 jazycích.
- **Stavový řádek pro každý svátek**: Samostatné nastavení zobrazení stylu psaní pro každý svátek a roční období.

<p align="center"><img src="docs/images/16-festive-fireworks-2027.jpg" width="260" alt="Novoroční ohňostroj 2027 v TKey"><br><sub>Efekty ohňostroje a sváteční přání v TKey.</sub></p>

<table>
<tr>
  <td align="center" width="25%"><img src="docs/images/17-learn-typing.jpg" width="180" alt="Výuka psaní"><br><sub>Výuka psaní</sub></td>
  <td align="center" width="25%"><img src="docs/images/18-room-trial-telex.jpg" width="180" alt="Zkušební místnost (Telex)"><br><sub>Zkušební místnost (Telex)</sub></td>
  <td align="center" width="25%"><img src="docs/images/19-room-trial-vni.jpg" width="180" alt="Zkušební místnost (VNI)"><br><sub>Zkušební místnost (VNI)</sub></td>
  <td align="center" width="25%"><img src="docs/images/20-typing-status-vni.jpg" width="180" alt="Stavový řádek a VNI"><br><sub>Stavový řádek a VNI</sub></td>
</tr>
</table>

## 🆕 Novinky ve verzi 1.0.41

- Rychlá kalkulačka na liště návrhů s srozumitelnými chybovými hláškami.
- Nástroje pro velikost písmen a diakritiku u vybraného textu.
- Samostatný jazyk pro každou aplikaci.
- Dlouhý text na liště se posouvá do strany, dlouhé fráze se posouvají a přibyla buňka NOTE.
- Posuvník „Pocit z psaní“ a řada kláves pro vývojáře.
- Styl psaní VNI.

<p align="center"><img src="docs/images/15-vni-typing-style.jpg" width="260" alt="VNI vyberete v nabídce „Typing style“ vedle Telexu a Simple Telexu."><br><sub>VNI vyberete v nabídce „Typing style“ vedle Telexu a Simple Telexu.</sub></p>

## 📸 Snímky obrazovky

<table>
<tr><td align="center" width="33%"><img src="docs/images/01-telex.jpg" width="200" alt="Psaní Telex"><br><sub>Psaní Telex</sub></td><td align="center" width="33%"><img src="docs/images/02-strip-emoji.jpg" width="200" alt="Emoji v liště"><br><sub>Emoji v liště</sub></td><td align="center" width="33%"><img src="docs/images/03-emoji-panel.jpg" width="200" alt="Panel emoji"><br><sub>Panel emoji</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/03b-emoji-large.jpg" width="200" alt="Velká emoji"><br><sub>Velká emoji</sub></td><td align="center" width="33%"><img src="docs/images/04-my-emoji.jpg" width="200" alt="Moje emoji"><br><sub>Moje emoji</sub></td><td align="center" width="33%"><img src="docs/images/05-notes.jpg" width="200" alt="Poznámky"><br><sub>Poznámky</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/06-clipboard.jpg" width="200" alt="Schránka"><br><sub>Schránka</sub></td><td align="center" width="33%"><img src="docs/images/07-shortcuts.jpg" width="200" alt="Zkratky"><br><sub>Zkratky</sub></td><td align="center" width="33%"><img src="docs/images/08-themes.jpg" width="200" alt="Motivy"><br><sub>Motivy</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/09-apps-off.jpg" width="200" alt="Aplikace bez TKey"><br><sub>Aplikace bez TKey</sub></td><td align="center" width="33%"><img src="docs/images/10-phrases.jpg" width="200" alt="Návrhy frází"><br><sub>Návrhy frází</sub></td><td align="center" width="33%"><img src="docs/images/11-about-credits.jpg" width="200" alt="O aplikaci a poděkování"><br><sub>O aplikaci a poděkování</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/12-one-handed-left.jpg" width="200" alt="Režim jedné ruky: Vlevo"><br><sub>Režim jedné ruky: Vlevo</sub></td><td align="center" width="33%"><img src="docs/images/13-one-handed-right.jpg" width="200" alt="Režim jedné ruky: Vpravo"><br><sub>Režim jedné ruky: Vpravo</sub></td><td align="center" width="33%"><img src="docs/images/14-settings-keyboard.jpg" width="200" alt="Zvuk kláves · Velikost klávesnice · Režim jedné ruky"><br><sub>Zvuk kláves · Velikost klávesnice · Režim jedné ruky</sub></td></tr>
</table>

## 🌐 15 jazyků rozhraní

Jazyk TKey vyberte v jeho nastavení.

<table>
<tr><td align="center" width="33%"><a href="README.vi.md"><img src="docs/images/lang-vi.jpg" width="200" alt="Tiếng Việt"></a><br><sub>🇻🇳 <a href="README.vi.md">Tiếng Việt</a></sub></td><td align="center" width="33%"><a href="README.md"><img src="docs/images/lang-en.jpg" width="200" alt="English"></a><br><sub>🇬🇧 <a href="README.md">English</a></sub></td><td align="center" width="33%"><a href="README.zh.md"><img src="docs/images/lang-zh.jpg" width="200" alt="中文"></a><br><sub>🇨🇳 <a href="README.zh.md">中文</a></sub></td></tr>
<tr><td align="center" width="33%"><a href="README.ru.md"><img src="docs/images/lang-ru.jpg" width="200" alt="Русский"></a><br><sub>🇷🇺 <a href="README.ru.md">Русский</a></sub></td><td align="center" width="33%"><a href="README.fr.md"><img src="docs/images/lang-fr.jpg" width="200" alt="Français"></a><br><sub>🇫🇷 <a href="README.fr.md">Français</a></sub></td><td align="center" width="33%"><a href="README.de.md"><img src="docs/images/lang-de.jpg" width="200" alt="Deutsch"></a><br><sub>🇩🇪 <a href="README.de.md">Deutsch</a></sub></td></tr>
<tr><td align="center" width="33%"><a href="README.uk.md"><img src="docs/images/lang-uk.jpg" width="200" alt="Українська"></a><br><sub>🇺🇦 <a href="README.uk.md">Українська</a></sub></td><td align="center" width="33%"><a href="README.cs.md"><img src="docs/images/lang-cs.jpg" width="200" alt="Čeština"></a><br><sub>🇨🇿 <a href="README.cs.md">Čeština</a></sub></td><td align="center" width="33%"><a href="README.ja.md"><img src="docs/images/lang-ja.jpg" width="200" alt="日本語"></a><br><sub>🇯🇵 <a href="README.ja.md">日本語</a></sub></td></tr>
<tr><td align="center" width="33%"><a href="README.ko.md"><img src="docs/images/lang-ko.jpg" width="200" alt="한국어"></a><br><sub>🇰🇷 <a href="README.ko.md">한국어</a></sub></td><td align="center" width="33%"><a href="README.km.md"><img src="docs/images/lang-km.jpg" width="200" alt="ខ្មែរ"></a><br><sub>🇰🇭 <a href="README.km.md">ខ្មែរ</a></sub></td><td align="center" width="33%"><a href="README.lo.md"><img src="docs/images/lang-lo.jpg" width="200" alt="ລາວ"></a><br><sub>🇱🇦 <a href="README.lo.md">ລາວ</a></sub></td></tr>
<tr><td align="center" width="33%"><a href="README.hi.md"><img src="docs/images/lang-hi.jpg" width="200" alt="हिन्दी"></a><br><sub>🇮🇳 <a href="README.hi.md">हिन्दी</a></sub></td><td align="center" width="33%"><a href="README.ta.md"><img src="docs/images/lang-ta.jpg" width="200" alt="தமிழ்"></a><br><sub>🇮🇳 <a href="README.ta.md">தமிழ்</a></sub></td><td align="center" width="33%"><a href="README.be.md"><img src="docs/images/lang-be.jpg" width="200" alt="Беларуская"></a><br><sub>🇧🇾 <a href="README.be.md">Беларуская</a></sub></td></tr>
</table>

## 🔄 Automatické přepínání angličtina/vietnamština

Přepínač **Automatické přepínání** v nastavení řídí veškeré automatické změny jazyka při psaní:

- **Zapnuto:** klávesnice přepne na angličtinu, když napíšete anglické slovo (například `ww` a mezera), a podle potřeby se vrátí. **Pauza 5 sekund** to krátce zastaví poté, co jazyk změníte ručně.
- **Vypnuto:** klávesnice **nikdy** nezmění jazyk sama. Volba Pauza je ztlumená, protože už nic nedělá. Ve standardním Telexu pak `ww` dá jen jedno "w" (napište `www`, abyste dostali "ww").
- **Angličtina pro web a e-mail** je samostatné nastavení: když je zapnuté, pole webové adresy a e-mailu vždy používají angličtinu bez ohledu na přepínač automatiky.

## 📱 Platformy

- **Android:** ve vývoji a testováno v reálném používání.
- **iOS a macOS:** odpovídající složky v repozitáři jsou kód zděděný z Vikey a TKey je **neupravoval ani netestoval**. Nemám Mac ani Linux, takže to zkusím na iPhonech přátel, až to půjde. Kdo máte zařízení a chcete pomoci, budete vítáni.

## 📥 Stažení a instalace

Stáhněte APK z Assets nejnovějšího vydání na stránce [Releases](../../releases). Po instalaci otevřete Nastavení telefonu, zapněte klávesnici TKey a vyberte ji jako aktivní.

## 🛡️ Upozornění Play Protect

TKey zatím není na Google Play, takže při první instalaci může Google Play Protect zobrazit níže uvedené obrazovky. U nové aplikace, kterou Play Protect ještě nezná, je to normální:

1. **Prohledat aplikaci** („App scan recommended“ na snímku): Play Protect nabídne odeslání APK Googlu k bezpečnostní kontrole. Klepněte na **Prohledat aplikaci**.
2. **Tato aplikace vypadá bezpečně** („This app looks safe“ na snímku): po kontrole klepněte na **Instalovat**.

<p>
<img src="docs/images/play-protect-scan.jpg" width="260" alt="Play Protect nabízí prohledání TKey">
<img src="docs/images/play-protect-safe.jpg" width="260" alt="Play Protect: tato aplikace vypadá bezpečně">
</p>

Můžete to také ověřit sami: zdrojový kód je veřejný v tomto repozitáři, APK ve Releases z něj sestavuje GitHub Actions a každé je podepsáno klíčem, jehož SHA-256 je uveden níže.

## 🐞 Zpětná vazba a hlášení chyb

Otevřete [Issue](../../issues/new) na GitHubu (je potřeba účet GitHub). Uveďte verzi (je dole na obrazovce nastavení TKey) a kroky k reprodukci.

## 🙏 Poděkování a licence

- Vikey, navrhl a vytvořil Tony Dinh.
- OpenKey, autor Tuyen Mai.
- TKey, nezávislá větev autora Tuấn Nguyễn (@tuannvbg): vývoj pro Android, nové funkce vznikly metodou vibe-coding spolu s Perplexity AI.
- Zdrojový kód je pod licencí **GPL-3.0**; TKey je také vydáván pod GPL-3.0. Viz soubor `LICENSE`.
- Hindština, tamilština a běloruština byly přidány jako poděkování zakladatelům Perplexity AI (Aravind Srinivas, Denis Yarats, Johnny Ho a Andy Konwinski), jejichž kořeny sahají také do Indie a Běloruska.

## 🔐 Oficiální podpis

Všechna APK TKey zveřejněná na GitHub Releases jsou podepsána stejným klíčem.

SHA-256: `60:EF:A6:9B:33:24:9F:DD:69:11:46:2B:F9:50:E9:AD:5B:92:EE:46:5E:91:65:A6:0B:6F:58:33:92:78:7E:A2`
