# TKey

[🇻🇳 Tiếng Việt](README.vi.md) · [🇬🇧 English](README.md) · [🇨🇳 中文](README.zh.md) · [🇷🇺 Русский](README.ru.md) · [🇫🇷 Français](README.fr.md) · 🇩🇪 **Deutsch** · [🇺🇦 Українська](README.uk.md) · [🇨🇿 Čeština](README.cs.md) · [🇯🇵 日本語](README.ja.md) · [🇰🇷 한국어](README.ko.md) · [🇰🇭 ខ្មែរ](README.km.md) · [🇱🇦 ລາວ](README.lo.md) · [🇮🇳 हिन्दी](README.hi.md) · [🇮🇳 தமிழ்](README.ta.md) · [🇧🇾 Беларуская](README.be.md)

> 🪟 Unter Windows werden Flaggen evtl. als Buchstaben (VN, GB) angezeigt. Behebe das mit [Flag Emoji for Windows Pro](https://github.com/tuannvbg/flag-emoji-for-windows-pro).

**TKey** ist eine vietnamesische Tastatur für Android, ein unabhängiger Zweig von Tuấn Nguyễn ([@tuannvbg](https://github.com/tuannvbg)) auf Basis von [Vikey](https://vikey.app) von Tony Dinh, das wiederum auf OpenKey von Tuyen Mai beruht.

Das Fundament stammt vom Vikey- und OpenKey-Team: Tipp-Engine, Wortvorschläge, Sprachmodelle, Emoji-Tastatur, feldabhängige Layouts und die VI/EN-Ecke. Im Dezember 2026 schloss dieses Team den iOS-Abgleich ab: Vorschlagsmodelle, Tastaturgeometrie und Farben, das Emoji-Raster und die vietnamesische Rechtschreibprüfung.

TKey beginnt am 20. Dezember 2026. Der erste Verhaltens-Patch verhindert den Wechsel zu Vietnamesisch bei ausgeschaltetem Schalter; seither kamen Notizen, Kürzel, Wortlernen, Farbdesigns, VNI neben Telex, Tippkurse, Festeffekte und eine Oberfläche in 15 Sprachen hinzu – bei Vikeys schneller und leichter Engine.

<p align="center"><img src="docs/images/02-strip-emoji.jpg" width="300" alt="TKey"></p>

<p align="center">
  <img src="readme_images/style-1-en-telex.jpg" width="180" alt="English Telex">
  <img src="readme_images/style-2-menu.jpg" width="180" alt="Menu">
  <img src="readme_images/style-3-vni-switches-to-vi.jpg" width="180" alt="VNI switches to Vietnamese">
  <img src="readme_images/style-4-typing-vietnamese.jpg" width="180" alt="Typing Vietnamese">
</p>


✨ Was TKey hinzufügt

- Telex, VNI und Telex + VNI, optional mit automatischen Zeichen
- Wort-, Phrasen- und Redewendungsvorschläge; lernt Ihre Wörter
- 10 Farbdesigns, Zahlenreihe, Einhandmodus, 5 Tastaturgrößen
- Notizen, Zwischenablage-Verlauf und Kürzel mit {date} {time} {clip}
- Emoji-Tastatur, Tipp-Visualisierung und Festeffekte nach Mondkalender
- Vietnamesische Tippkurse und eine Oberfläche in 15 Sprachen

## 🤝 TKey und Vikey

- **Vikey** wurde von Tony Dinh entworfen und entwickelt, auf Basis des Open-Source-Projekts **OpenKey** von Tuyen Mai.
- **TKey** ist ein eigenständiger Zweig von Tuấn Nguyễn auf Basis von Vikey: Die Android-Entwicklung stammt von Tuấn Nguyễn, die neuen Funktionen entstanden per Vibe-Coding gemeinsam mit Perplexity AI.
- TKey ist nicht mit den Vikey-Autoren verbunden und ersetzt Vikey nicht. Beide Apps lassen sich nebeneinander installieren (TKey nutzt eine eigene App-ID, `io.github.tuannvbg.tkey`).
- Wenn du die Original-App möchtest, nutze Vikey auf [vikey.app](https://vikey.app).

<!-- who-did-what -->

### Wer was gemacht hat

Das lässt sich im Git-Verlauf prüfen: Der letzte Vikey-Commit vor dem Start von TKey ist `ccfce22`; alles danach stammt von TKey.

**Von Vikey übernommen**

- Eingabe-Engine mit Telex und Simple Telex
- Automatischer Wechsel Englisch/Vietnamesisch und „Englisch für Web und E-Mail“
- Rechtschreibprüfung, Taste zurückgeben bei ungültigem Wort, moderne Tonsetzung (hoà/hòa)
- Wortvorschläge, Autokorrektur, automatische Großschreibung
- Haptisches Feedback und Punkt durch doppeltes Leerzeichen
- Umgang mit Teencode, Code und Slang; Emoji-Panel mit zweisprachiger Suche

**Von TKey hinzugefügt**

- Notizen, Zwischenablage-Verlauf, Textkürzel
- Emojis in der Vorschlagsleiste, Phrasenvorschläge, gelernte Wörter, Taschenrechner, Werkzeug für Groß-/Kleinschreibung und Diakritika
- Eingabearten VNI und gemischt, Tipp-Lektionen, Übungsraum, automatischer Zirkumflex (experimentell)
- Designs, Zahlenreihe, Entwicklerreihe, Tastengröße, Einhandmodus
- Taste neben der Leertaste (bei Vikey nur „Tastatur wechseln“; TKey ergänzt Punkt, TKey-Einstellungen, Notizen), Tastentöne und Tippgefühl
- Tippeffekte, Saisoneffekte, Feste und Feuerwerk
- Apps, in denen TKey aus ist, Sprache pro App, JSON-Export und -Import
- 15 Oberflächensprachen, keine Internet-Berechtigung

## 💡 Warum TKey

Ich nutze Vikey jeden Tag und wollte noch ein paar Dinge direkt auf der Tastatur: schnelle Notizen, einen Blick auf das gerade Kopierte, Kürzel für häufige Phrasen und Emoji-Vorschläge. TKey wurde genau dafür gemacht.

## 🤖 Per Vibe-Coding gebaut

TKey ist per Vibe-Coding entstanden: Ein ehemaliger Berufsprogrammierer, neu bei Kotlin, beschrieb Ideen und Logik, testete auf einem echten Gerät und suchte Fehler, während [Perplexity AI](https://www.perplexity.ai) den Code schrieb, auf Basis von Vikey von Tony Dinh. Ich empfehle allen, Vibe-Coding auszuprobieren, weil es zeigt, wie sehr sich KI verbessert, aber wer baut, muss weiterhin testen und für das Ergebnis geradestehen.

<!-- tested-on-real-phone -->

Jede TKey-Funktion wird vor der Veröffentlichung von Tuấn Nguyễn auf einem echten Telefon getestet und selbst debuggt; Perplexity AI hilft beim Schreiben von Code und Dokumentation.

## ✨ Neue Funktionen

| Funktion | Beschreibung |
|---|---|
| 😀 Emoji | Emoji-Vorschläge in der Leiste beim Tippen eines Wortes ("mưa" ergibt 🌧, "xe hơi" ergibt 🚗), ein vollständiges Emoji-Panel mit Suche und Kategorien und „Meine Emoji“ für eigene Wort-Emoji-Paare. Wahlweise Vikeys Original-Raster oder große Emoji. |
| 💬 Phrasenvorschläge | Direkt nach einem Wort bietet die Leiste es mit dem häufig folgenden Wort an ("bão" ergibt "bão táp"); tippe, um beide zu übernehmen. TKey lernt deine häufigsten Wörter nur auf deinem Telefon und überspringt Passwort-, Web- und E-Mail-Felder. Eigene Redewendungen und Phrasen sind möglich. |
| 📝 Notizen | Speichern, anheften, suchen, sortieren, mehrere Notizen hintereinander eingeben, Warnung beim Verlassen ohne Speichern. |
| 📋 Zwischenablage-Verlauf | Verlauf des Kopierten zum erneuten Einfügen; sensible Inhalte (Passwörter) werden übersprungen. |
| ⚡ Kürzel | Kürzel eintippen und Leertaste drücken, um es durch die volle Phrase zu ersetzen (z. B. wird `vn` zu "Việt Nam"); mit Anheften, Suche, Sortierung und Löschen mit Bestätigung. |
| 🎨 Designs und Zahlenreihe | Zehn Farbdesigns plus Automatisch (folgt dem hellen oder dunklen Modus), eine optionale Zahlenreihe über den Buchstaben und ein optionales Zahnrad in der Leiste, das die TKey-Einstellungen mit einem Tipp öffnet. |
| 🚫 Apps ohne TKey | In den Apps, die du auswählst, tippt die Tastatur genau das, was du drückst: kein Telex, keine Vorschläge, keine Autokorrektur. Gut für Termux oder Spiele. |
| 💾 Export und Import | Sichere Notizen, Kürzel, gelernte Wörter, deine Emoji und Redewendungen in einer JSON-Datei; der Import führt zusammen und überspringt Duplikate. |
| 🌐 15 Oberflächensprachen | Einstellungen, Tastatur-Panels und Build-Notizen folgen der Sprache, die du für TKey wählst. |
| 🔒 Keine Internet-Berechtigung | TKey fordert von Android keine Internet-Berechtigung an, daher kann nichts von dem, was Sie tippen, Ihr Gerät verlassen. Notizen, Kürzel und gelernte Wörter bleiben auf dem Telefon. Prüfen Sie es unter Android-Einstellungen › Apps › TKey › Berechtigungen. |

<p align="center"><img src="docs/images/no-permissions.jpg" width="260" alt="Android-Bildschirm „App-Berechtigungen“ für TKey: keine Berechtigung erteilt, keine verweigert."><br><sub>Android-Bildschirm „App-Berechtigungen“ für TKey: keine Berechtigung erteilt, keine verweigert.</sub></p>

<!-- tkey-news-1.0.42 -->
## Neu in Version 1.0.42

Wählen Sie Telex, VNI oder den gemischten Stil **Telex + VNI** (beides gleichzeitig). Eine Zeile auf der Tastatur zeigt die aktive Methode. Die Auswahl in den Einstellungen schaltet auf Vietnamesisch um, oder Sie behalten den aktuellen EN/VI-Modus.

Die experimentelle Option **automatisches Schließen** schließt iê, ươ und uô von selbst (tieng1 ergibt tiếng). Probieren Sie sie im Übungsraum auch im ausgeschalteten Zustand und schalten Sie sie nur ein, wenn sie Ihnen gefällt. Wer Telex oder VNI noch nicht kennt, beginnt mit den Lektionen.

## 🆕 Was ist neu in 1.0.42

🎬 **Demovideo**: [Komplettes Walkthrough-Video zu TKey 1.0.42 ansehen (MP4, 04:43)](https://github.com/tuannvbg/TKey/releases/download/v1.0.42/G1REC_2026_1227_015903.mp4)

- **Tippstil-Umschalter & adaptive Statuszeile**: Schnellmenü für Telex, Simple Telex 1 & 2, VNI und Telex + VNI; adaptive Statusanzeige über der Tastatur.
- **Vietnamesisch-Tippen lernen**: 19 interaktive Übungen mit Tastenhinweisen, automatischem Fokus und Wiederherstellung des Stils beim Verlassen.
- **Probierstube für automatische Akzente**: Komplexe Diphthonge (`tiếng`, `người`, `rượu`) ohne manuelle Dachzeichen üben; schneller Wechsel zwischen Telex und VNI.
- **Feste & Großes Feuerwerk**: 18 Feste mit funkelndem Feuerwerk, goldenem Glanztext und Festtagsgrüßen in 15 Sprachen.
- **Statuszeile je Fest umschaltbar**: Steuern Sie die Tippstilanzeige individuell für jedes Fest und jede Jahreszeit.

<p align="center"><img src="docs/images/16-festive-fireworks-2027.jpg" width="260" alt="Neujahrsfeuerwerk 2027 in TKey"><br><sub>Feuerwerkseffekte und Festtagsgrüße in TKey.</sub></p>

<table>
<tr>
  <td align="center" width="25%"><img src="docs/images/17-learn-typing.jpg" width="180" alt="Tippen lernen"><br><sub>Tippen lernen</sub></td>
  <td align="center" width="25%"><img src="docs/images/18-room-trial-telex.jpg" width="180" alt="Probierstube (Telex)"><br><sub>Probierstube (Telex)</sub></td>
  <td align="center" width="25%"><img src="docs/images/19-room-trial-vni.jpg" width="180" alt="Probierstube (VNI)"><br><sub>Probierstube (VNI)</sub></td>
  <td align="center" width="25%"><img src="docs/images/20-typing-status-vni.jpg" width="180" alt="Statusanzeige & VNI"><br><sub>Statusanzeige & VNI</sub></td>
</tr>
</table>

## 🆕 Neu in 1.0.41

- Schneller Taschenrechner in der Vorschlagsleiste mit verständlichen Fehlermeldungen.
- Werkzeuge für Groß-/Kleinschreibung und Akzente bei markiertem Text.
- Eine Sprache pro App.
- Langer Text in der Leiste scrollt seitlich, lange Wendungen gleiten, dazu eine NOTE-Zelle.
- Ein Regler „Tippgefühl“ und eine Tastenreihe für Entwickler.
- Der Eingabestil VNI.

<p align="center"><img src="docs/images/15-vni-typing-style.jpg" width="260" alt="VNI unter „Typing style“ wählen, neben Telex und Simple Telex."><br><sub>VNI unter „Typing style“ wählen, neben Telex und Simple Telex.</sub></p>

## 📸 Screenshots

<table>
<tr><td align="center" width="33%"><img src="docs/images/01-telex.jpg" width="200" alt="Telex-Eingabe"><br><sub>Telex-Eingabe</sub></td><td align="center" width="33%"><img src="docs/images/02-strip-emoji.jpg" width="200" alt="Emoji in der Leiste"><br><sub>Emoji in der Leiste</sub></td><td align="center" width="33%"><img src="docs/images/03-emoji-panel.jpg" width="200" alt="Emoji-Panel"><br><sub>Emoji-Panel</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/03b-emoji-large.jpg" width="200" alt="Große Emojis"><br><sub>Große Emojis</sub></td><td align="center" width="33%"><img src="docs/images/04-my-emoji.jpg" width="200" alt="Meine Emoji"><br><sub>Meine Emoji</sub></td><td align="center" width="33%"><img src="docs/images/05-notes.jpg" width="200" alt="Notizen"><br><sub>Notizen</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/06-clipboard.jpg" width="200" alt="Zwischenablage"><br><sub>Zwischenablage</sub></td><td align="center" width="33%"><img src="docs/images/07-shortcuts.jpg" width="200" alt="Kürzel"><br><sub>Kürzel</sub></td><td align="center" width="33%"><img src="docs/images/08-themes.jpg" width="200" alt="Designs"><br><sub>Designs</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/09-apps-off.jpg" width="200" alt="Apps ohne TKey"><br><sub>Apps ohne TKey</sub></td><td align="center" width="33%"><img src="docs/images/10-phrases.jpg" width="200" alt="Phrasenvorschläge"><br><sub>Phrasenvorschläge</sub></td><td align="center" width="33%"><img src="docs/images/11-about-credits.jpg" width="200" alt="Info und Danksagungen"><br><sub>Info und Danksagungen</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/12-one-handed-left.jpg" width="200" alt="Einhandmodus: Links"><br><sub>Einhandmodus: Links</sub></td><td align="center" width="33%"><img src="docs/images/13-one-handed-right.jpg" width="200" alt="Einhandmodus: Rechts"><br><sub>Einhandmodus: Rechts</sub></td><td align="center" width="33%"><img src="docs/images/14-settings-keyboard.jpg" width="200" alt="Tastenton · Tastaturgröße · Einhandmodus"><br><sub>Tastenton · Tastaturgröße · Einhandmodus</sub></td></tr>
</table>

## 🌐 15 Oberflächensprachen

Wähle die Sprache von TKey in den Einstellungen.

<table>
<tr><td align="center" width="33%"><a href="README.vi.md"><img src="docs/images/lang-vi.jpg" width="200" alt="Tiếng Việt"></a><br><sub>🇻🇳 <a href="README.vi.md">Tiếng Việt</a></sub></td><td align="center" width="33%"><a href="README.md"><img src="docs/images/lang-en.jpg" width="200" alt="English"></a><br><sub>🇬🇧 <a href="README.md">English</a></sub></td><td align="center" width="33%"><a href="README.zh.md"><img src="docs/images/lang-zh.jpg" width="200" alt="中文"></a><br><sub>🇨🇳 <a href="README.zh.md">中文</a></sub></td></tr>
<tr><td align="center" width="33%"><a href="README.ru.md"><img src="docs/images/lang-ru.jpg" width="200" alt="Русский"></a><br><sub>🇷🇺 <a href="README.ru.md">Русский</a></sub></td><td align="center" width="33%"><a href="README.fr.md"><img src="docs/images/lang-fr.jpg" width="200" alt="Français"></a><br><sub>🇫🇷 <a href="README.fr.md">Français</a></sub></td><td align="center" width="33%"><a href="README.de.md"><img src="docs/images/lang-de.jpg" width="200" alt="Deutsch"></a><br><sub>🇩🇪 <a href="README.de.md">Deutsch</a></sub></td></tr>
<tr><td align="center" width="33%"><a href="README.uk.md"><img src="docs/images/lang-uk.jpg" width="200" alt="Українська"></a><br><sub>🇺🇦 <a href="README.uk.md">Українська</a></sub></td><td align="center" width="33%"><a href="README.cs.md"><img src="docs/images/lang-cs.jpg" width="200" alt="Čeština"></a><br><sub>🇨🇿 <a href="README.cs.md">Čeština</a></sub></td><td align="center" width="33%"><a href="README.ja.md"><img src="docs/images/lang-ja.jpg" width="200" alt="日本語"></a><br><sub>🇯🇵 <a href="README.ja.md">日本語</a></sub></td></tr>
<tr><td align="center" width="33%"><a href="README.ko.md"><img src="docs/images/lang-ko.jpg" width="200" alt="한국어"></a><br><sub>🇰🇷 <a href="README.ko.md">한국어</a></sub></td><td align="center" width="33%"><a href="README.km.md"><img src="docs/images/lang-km.jpg" width="200" alt="ខ្មែរ"></a><br><sub>🇰🇭 <a href="README.km.md">ខ្មែរ</a></sub></td><td align="center" width="33%"><a href="README.lo.md"><img src="docs/images/lang-lo.jpg" width="200" alt="ລາວ"></a><br><sub>🇱🇦 <a href="README.lo.md">ລາວ</a></sub></td></tr>
<tr><td align="center" width="33%"><a href="README.hi.md"><img src="docs/images/lang-hi.jpg" width="200" alt="हिन्दी"></a><br><sub>🇮🇳 <a href="README.hi.md">हिन्दी</a></sub></td><td align="center" width="33%"><a href="README.ta.md"><img src="docs/images/lang-ta.jpg" width="200" alt="தமிழ்"></a><br><sub>🇮🇳 <a href="README.ta.md">தமிழ்</a></sub></td><td align="center" width="33%"><a href="README.be.md"><img src="docs/images/lang-be.jpg" width="200" alt="Беларуская"></a><br><sub>🇧🇾 <a href="README.be.md">Беларуская</a></sub></td></tr>
</table>

## 🔄 Automatischer Wechsel Englisch/Vietnamesisch

Der Schalter **Automatisch wechseln** in den Einstellungen steuert den gesamten automatischen Sprachwechsel beim Tippen:

- **Ein:** Die Tastatur wechselt zu Englisch, wenn du ein englisches Wort tippst (z. B. `ww` und Leertaste), und wechselt bei Bedarf zurück. **5 Sekunden Pause** hält das nach einem manuellen Sprachwechsel kurz an.
- **Aus:** Die Tastatur wechselt die Sprache **nie** von selbst. Die Pause-Option ist abgeblendet, weil sie nichts mehr bewirkt. Im Standard-Telex ergibt `ww` dann nur ein "w" (tippe `www` für "ww").
- **Englisch für Web und E-Mail** ist eine eigene Einstellung: Wenn aktiv, nutzen Webadress- und E-Mail-Felder immer Englisch, unabhängig vom Automatik-Schalter.

## 📱 Plattformen

- **Android:** in Entwicklung und im echten Einsatz getestet.
- **iOS und macOS:** Die entsprechenden Ordner im Repository sind von Vikey geerbter Code und wurden von TKey **weder geändert noch getestet**. Ich habe keinen Mac oder Linux-Rechner und probiere es bei Gelegenheit auf iPhones von Freunden aus. Wer ein Gerät hat und helfen möchte, ist herzlich willkommen.

## 📥 Download und Installation

Lade die APK aus den Assets der neuesten Version unter [Releases](../../releases) herunter. Öffne nach der Installation die Einstellungen deines Telefons, aktiviere die TKey-Tastatur und wähle sie als aktive Tastatur.

## 🛡️ Play-Protect-Warnungen

TKey ist noch nicht bei Google Play. Bei der ersten Installation kann Google Play Protect daher die folgenden Bildschirme zeigen. Das ist bei einer neuen App, die Play Protect noch nicht kennt, normal:

1. **App scannen** („App scan recommended“ im Screenshot): Play Protect bietet an, die APK zur Sicherheitsprüfung an Google zu senden. Tippe auf **App scannen**.
2. **Diese App scheint sicher zu sein** („This app looks safe“ im Screenshot): Tippe nach dem Scan auf **Installieren**.

<p>
<img src="docs/images/play-protect-scan.jpg" width="260" alt="Play Protect bietet an, TKey zu scannen">
<img src="docs/images/play-protect-safe.jpg" width="260" alt="Play Protect: Diese App scheint sicher zu sein">
</p>

Du kannst es auch selbst prüfen: Der Quellcode ist in diesem Repository öffentlich, die APKs unter Releases werden von GitHub Actions daraus gebaut und jede ist mit dem Schlüssel signiert, dessen SHA-256 unten steht.

## 🐞 Feedback und Fehlerberichte

Öffne ein [Issue](../../issues/new) auf GitHub (ein GitHub-Konto ist nötig). Gib bitte die Version (unten in den TKey-Einstellungen) und die Schritte zur Reproduktion an.

## 🙏 Danksagungen und Lizenz

- Vikey, entworfen und entwickelt von Tony Dinh.
- OpenKey, von Tuyen Mai.
- TKey, eigenständiger Zweig von Tuấn Nguyễn (@tuannvbg): Android-Entwicklung, neue Funktionen per Vibe-Coding gemeinsam mit Perplexity AI.
- Der Quellcode steht unter der **GPL-3.0**-Lizenz; TKey erscheint ebenfalls unter GPL-3.0. Siehe die Datei `LICENSE`.
- Hindi, Tamil und Belarussisch wurden als Dank an die Gründer von Perplexity AI (Aravind Srinivas, Denis Yarats, Johnny Ho und Andy Konwinski) ergänzt, deren Wurzeln auch in Indien und Belarus liegen.

## 🔐 Offizielle Signatur

Alle auf GitHub Releases veröffentlichten TKey-APKs sind mit demselben Schlüssel signiert.

SHA-256: `60:EF:A6:9B:33:24:9F:DD:69:11:46:2B:F9:50:E9:AD:5B:92:EE:46:5E:91:65:A6:0B:6F:58:33:92:78:7E:A2`
