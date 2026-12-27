# TKey

[🇻🇳 Tiếng Việt](README.vi.md) · 🇬🇧 **English** · [🇨🇳 中文](README.zh.md) · [🇷🇺 Русский](README.ru.md) · [🇫🇷 Français](README.fr.md) · [🇩🇪 Deutsch](README.de.md) · [🇺🇦 Українська](README.uk.md) · [🇨🇿 Čeština](README.cs.md) · [🇯🇵 日本語](README.ja.md) · [🇰🇷 한국어](README.ko.md) · [🇰🇭 ខ្មែរ](README.km.md) · [🇱🇦 ລາວ](README.lo.md) · [🇮🇳 हिन्दी](README.hi.md) · [🇮🇳 தமிழ்](README.ta.md) · [🇧🇾 Беларуская](README.be.md)

> 🪟 On Windows the flags may show as letters (VN, GB). Fix it with [Flag Emoji for Windows Pro](https://github.com/tuannvbg/flag-emoji-for-windows-pro).

**TKey** is a Vietnamese keyboard for Android, an independent branch by Tuấn Nguyễn ([@tuannvbg](https://github.com/tuannvbg)) based on [Vikey](https://vikey.app) by Tony Dinh, which is itself based on OpenKey by Tuyen Mai.

The foundation comes from the Vikey and OpenKey team: the typing engine, word suggestions, language models, emoji keyboard, field-aware layouts and the VI/EN corner. In December 2026 that group completed the iOS parity pass, bringing over the suggestion models, keyboard geometry and colours, the emoji grid and Vietnamese spelling checks.

TKey starts on 20 December 2026. Its first behavioural patch stopped the keyboard from switching to Vietnamese while the toggle was off, and since then it has added notes, shortcuts, learned words, colour themes, VNI alongside Telex, typing lessons, festival effects and a 15-language interface, while keeping Vikey's fast and light engine.

<p align="center"><img src="docs/images/02-strip-emoji.jpg" width="300" alt="TKey"></p>

<p align="center">
  <img src="readme_images/style-1-en-telex.jpg" width="180" alt="English Telex">
  <img src="readme_images/style-2-menu.jpg" width="180" alt="Menu">
  <img src="readme_images/style-3-vni-switches-to-vi.jpg" width="180" alt="VNI switches to Vietnamese">
  <img src="readme_images/style-4-typing-vietnamese.jpg" width="180" alt="Typing Vietnamese">
</p>


✨ What TKey adds

- Telex, VNI and Telex + VNI, plus optional auto-accent
- Word, phrase and idiom suggestions; learns the words you type
- 10 colour themes, number row, one-handed mode, 5 keyboard sizes
- Notes, clipboard history and shortcuts with {date} {time} {clip}
- Emoji keyboard, typing visualizer and lunar-calendar festival effects
- Vietnamese typing lessons and a 15-language interface

## 🤝 TKey and Vikey

- **Vikey** is designed and built by Tony Dinh, based on the open-source **OpenKey** project by Tuyen Mai.
- **TKey** is an independent branch by Tuấn Nguyễn built on Vikey: Android development by Tuấn Nguyễn, with the new features vibe-coded together with Perplexity AI.
- TKey is not affiliated with the Vikey authors and does not replace Vikey. The two apps install side by side (TKey uses its own application ID, `io.github.tuannvbg.tkey`).
- If you want the original app, use Vikey at [vikey.app](https://vikey.app).

<!-- who-did-what -->

### Who built what

You can verify this in the git history: the last Vikey commit before TKey started is `ccfce22`; everything after it is TKey.

**From Vikey (inherited)**

- Typing engine with Telex and Simple Telex
- Auto English/Vietnamese switching and “English for web, email”
- Spell check, restore the key when the word is invalid, modern tone placement (hoà/hòa)
- Word suggestions, auto-correct, auto-capitalise
- Haptic feedback and the double-space period
- Teencode, code and slang handling; emoji panel with bilingual search

**Added by TKey**

- Notes, clipboard history and text shortcuts
- Emoji on the suggestion strip, phrase suggestions, learned words, calculator, case and diacritics tool
- VNI and mixed typing styles, Typing lessons, Practice room, automatic circumflex (experimental)
- Themes, number row, developer row, key size, one-handed mode
- The key beside the space bar (Vikey only had “switch keyboard”; TKey adds period, TKey settings, notes), key sounds and typing feel
- Typing effects, seasonal effects, festivals and fireworks
- Apps that turn TKey off, per-app language, JSON export and import
- 15 interface languages, no Internet permission

## 💡 Why TKey

I use Vikey every day and wanted a few more things right on the keyboard: quick notes, a look back at what I just copied, text shortcuts for phrases I use often, and emoji suggestions. TKey was made to meet exactly those needs.

## 🤖 Made by vibe-coding

TKey is vibe-coded: a former professional programmer who is new to Kotlin described the ideas and logic, tested on a real device and debugged, while [Perplexity AI](https://www.perplexity.ai) wrote the code, on top of Vikey by Tony Dinh. I encourage everyone to try vibe-coding, because it shows how much AI is improving, but the person building still has to test and take responsibility for the result.

<!-- tested-on-real-phone -->

Every TKey feature is tested on a real phone and debugged by Tuấn Nguyễn before release; Perplexity AI helps write the code and documentation.

## ✨ Added features

| Feature | Description |
|---|---|
| 😀 Emoji | Emoji suggested in the strip as you type a word ("mưa" gives 🌧, "xe hơi" gives 🚗), a full emoji panel with search and categories, and "My emoji" for your own word-to-emoji pairs. Choose Vikey’s original grid or big emoji. |
| 💬 Phrase suggestions | Right after a word the strip offers it with the word that often follows ("bão" gives "bão táp"); tap to add both. TKey learns the words you use most, only on your phone, and skips password, web and email fields. You can add your own idioms and phrases. |
| 📝 Notes | Save, pin, search, sort, enter several notes in a row, warning when you leave unsaved. |
| 📋 Clipboard history | History of what you copied so you can paste it again; sensitive content (passwords) is skipped. |
| ⚡ Shortcuts | Type an abbreviation and press space to replace it with the full phrase (for example `vn` becomes "Việt Nam"); with pin, search, sort and delete with confirmation. |
| 🎨 Themes and number row | Ten colour themes plus Automatic (follows light or dark mode), an optional number row above the letters, and an optional gear on the strip that opens TKey settings in one tap. |
| 🚫 Apps where TKey is off | In the apps you pick, the keyboard types exactly what you press: no Telex, no suggestions, no auto-correct. Good for Termux or games. |
| 💾 Export and import | Back up notes, shortcuts, learned words, your emoji and your idioms to a JSON file; import merges and skips duplicates. |
| 🌐 15 interface languages | The settings, keyboard panels and build notes follow the language you pick for TKey. |
| 🔒 No Internet permission | TKey does not ask Android for the Internet permission, so nothing you type can leave your device. Notes, shortcuts and learned words stay on the phone. You can check it in Android Settings › Apps › TKey › Permissions. |

<p align="center"><img src="docs/images/no-permissions.jpg" width="260" alt="Android’s App permissions screen for TKey: no permissions allowed, none denied."><br><sub>Android’s App permissions screen for TKey: no permissions allowed, none denied.</sub></p>

<!-- tkey-news-1.0.42 -->
## What’s new in 1.0.42

Pick one of three typing styles: Telex, VNI, or the mixed **Telex + VNI** style (use both at once). A "Typing style" line on the keyboard shows which one is active, so you no longer have to guess. Choosing a style in Settings switches to Vietnamese, or you can keep the current EN/VI mode.

The experimental **Auto-close marks** option closes iê, ươ and uô by itself (tieng1 gives tiếng), saving key presses. Try it in the try-out room even while it is off, and turn it on only if you like it. If you don’t know Telex or VNI yet, start with the typing lessons.

## 🆕 What’s new in 1.0.42

🎬 **Video walkthrough**: [Watch the full onboarding and feature walkthrough of TKey 1.0.42 (MP4, 04:43)](https://github.com/tuannvbg/TKey/releases/download/v1.0.42/G1REC_2026_1227_015903.mp4)

- **Typing style switcher & Adaptive status**: Quick menu for Telex, Simple Telex 1 & 2, VNI, and Telex + VNI; adaptive status line above the keyboard.
- **Learn Vietnamese typing (`TypingLessonScreen`)**: 19 interactive practice lines with live key guides, auto-focus on enter, and automatic typing style restoration on exit.
- **Auto-close marks try-out room (`SmartRoomScreen`)**: Practice typing complex diphthongs (`tiếng`, `người`, `rượu`) without manual roof accents; instant tab switcher between Telex and VNI.
- **Festivals & Grand Fireworks**: 18 Vietnamese and international festivals with grand fireworks, glowing golden text effects, and multilingual greetings.
- **Per-festival typing style line**: Easily toggle the typing style indicator independently for each festival and season.

<p align="center"><img src="docs/images/16-festive-fireworks-2027.jpg" width="260" alt="Happy New Year 2027 grand fireworks effect in TKey"><br><sub>Grand fireworks effect and festive greetings on TKey.</sub></p>

<table>
<tr>
  <td align="center" width="25%"><img src="docs/images/17-learn-typing.jpg" width="180" alt="Learn Vietnamese typing"><br><sub>Learn Vietnamese typing</sub></td>
  <td align="center" width="25%"><img src="docs/images/18-room-trial-telex.jpg" width="180" alt="Try-out room (Telex)"><br><sub>Try-out room (Telex)</sub></td>
  <td align="center" width="25%"><img src="docs/images/19-room-trial-vni.jpg" width="180" alt="Try-out room (VNI)"><br><sub>Try-out room (VNI)</sub></td>
  <td align="center" width="25%"><img src="docs/images/20-typing-status-vni.jpg" width="180" alt="Typing style & VNI"><br><sub>Typing style & VNI</sub></td>
</tr>
</table>

## 🆕 What’s new in 1.0.41

- A quick calculator on the strip, with friendly error messages.
- Case and accent tools for selected text.
- A language per app.
- Long strip text scrolls sideways, long phrase cells slide, and there is a NOTE cell.
- A "Typing feel" slider and a developer key row.
- The VNI typing style.

<p align="center"><img src="docs/images/15-vni-typing-style.jpg" width="260" alt="Pick VNI in Typing style, next to Telex and Simple Telex."><br><sub>Pick VNI in Typing style, next to Telex and Simple Telex.</sub></p>

## 📸 Screenshots

<table>
<tr><td align="center" width="33%"><img src="docs/images/01-telex.jpg" width="200" alt="Telex typing"><br><sub>Telex typing</sub></td><td align="center" width="33%"><img src="docs/images/02-strip-emoji.jpg" width="200" alt="Emoji in the strip"><br><sub>Emoji in the strip</sub></td><td align="center" width="33%"><img src="docs/images/03-emoji-panel.jpg" width="200" alt="Emoji panel"><br><sub>Emoji panel</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/03b-emoji-large.jpg" width="200" alt="Large emoji"><br><sub>Large emoji</sub></td><td align="center" width="33%"><img src="docs/images/04-my-emoji.jpg" width="200" alt="My emoji"><br><sub>My emoji</sub></td><td align="center" width="33%"><img src="docs/images/05-notes.jpg" width="200" alt="Notes"><br><sub>Notes</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/06-clipboard.jpg" width="200" alt="Clipboard"><br><sub>Clipboard</sub></td><td align="center" width="33%"><img src="docs/images/07-shortcuts.jpg" width="200" alt="Shortcuts"><br><sub>Shortcuts</sub></td><td align="center" width="33%"><img src="docs/images/08-themes.jpg" width="200" alt="Themes"><br><sub>Themes</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/09-apps-off.jpg" width="200" alt="Apps where TKey is off"><br><sub>Apps where TKey is off</sub></td><td align="center" width="33%"><img src="docs/images/10-phrases.jpg" width="200" alt="Phrase suggestions"><br><sub>Phrase suggestions</sub></td><td align="center" width="33%"><img src="docs/images/11-about-credits.jpg" width="200" alt="About and credits"><br><sub>About and credits</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/12-one-handed-left.jpg" width="200" alt="One-handed mode: Left"><br><sub>One-handed mode: Left</sub></td><td align="center" width="33%"><img src="docs/images/13-one-handed-right.jpg" width="200" alt="One-handed mode: Right"><br><sub>One-handed mode: Right</sub></td><td align="center" width="33%"><img src="docs/images/14-settings-keyboard.jpg" width="200" alt="Key click sound · Keyboard size · One-handed mode"><br><sub>Key click sound · Keyboard size · One-handed mode</sub></td></tr>
</table>

## 🌐 15 interface languages

Pick TKey’s language in its settings.

<table>
<tr><td align="center" width="33%"><a href="README.vi.md"><img src="docs/images/lang-vi.jpg" width="200" alt="Tiếng Việt"></a><br><sub>🇻🇳 <a href="README.vi.md">Tiếng Việt</a></sub></td><td align="center" width="33%"><a href="README.md"><img src="docs/images/lang-en.jpg" width="200" alt="English"></a><br><sub>🇬🇧 <a href="README.md">English</a></sub></td><td align="center" width="33%"><a href="README.zh.md"><img src="docs/images/lang-zh.jpg" width="200" alt="中文"></a><br><sub>🇨🇳 <a href="README.zh.md">中文</a></sub></td></tr>
<tr><td align="center" width="33%"><a href="README.ru.md"><img src="docs/images/lang-ru.jpg" width="200" alt="Русский"></a><br><sub>🇷🇺 <a href="README.ru.md">Русский</a></sub></td><td align="center" width="33%"><a href="README.fr.md"><img src="docs/images/lang-fr.jpg" width="200" alt="Français"></a><br><sub>🇫🇷 <a href="README.fr.md">Français</a></sub></td><td align="center" width="33%"><a href="README.de.md"><img src="docs/images/lang-de.jpg" width="200" alt="Deutsch"></a><br><sub>🇩🇪 <a href="README.de.md">Deutsch</a></sub></td></tr>
<tr><td align="center" width="33%"><a href="README.uk.md"><img src="docs/images/lang-uk.jpg" width="200" alt="Українська"></a><br><sub>🇺🇦 <a href="README.uk.md">Українська</a></sub></td><td align="center" width="33%"><a href="README.cs.md"><img src="docs/images/lang-cs.jpg" width="200" alt="Čeština"></a><br><sub>🇨🇿 <a href="README.cs.md">Čeština</a></sub></td><td align="center" width="33%"><a href="README.ja.md"><img src="docs/images/lang-ja.jpg" width="200" alt="日本語"></a><br><sub>🇯🇵 <a href="README.ja.md">日本語</a></sub></td></tr>
<tr><td align="center" width="33%"><a href="README.ko.md"><img src="docs/images/lang-ko.jpg" width="200" alt="한국어"></a><br><sub>🇰🇷 <a href="README.ko.md">한국어</a></sub></td><td align="center" width="33%"><a href="README.km.md"><img src="docs/images/lang-km.jpg" width="200" alt="ខ្មែរ"></a><br><sub>🇰🇭 <a href="README.km.md">ខ្មែរ</a></sub></td><td align="center" width="33%"><a href="README.lo.md"><img src="docs/images/lang-lo.jpg" width="200" alt="ລາວ"></a><br><sub>🇱🇦 <a href="README.lo.md">ລາວ</a></sub></td></tr>
<tr><td align="center" width="33%"><a href="README.hi.md"><img src="docs/images/lang-hi.jpg" width="200" alt="हिन्दी"></a><br><sub>🇮🇳 <a href="README.hi.md">हिन्दी</a></sub></td><td align="center" width="33%"><a href="README.ta.md"><img src="docs/images/lang-ta.jpg" width="200" alt="தமிழ்"></a><br><sub>🇮🇳 <a href="README.ta.md">தமிழ்</a></sub></td><td align="center" width="33%"><a href="README.be.md"><img src="docs/images/lang-be.jpg" width="200" alt="Беларуская"></a><br><sub>🇧🇾 <a href="README.be.md">Беларуская</a></sub></td></tr>
</table>

## ⌨️ Typing style and language

Picking a typing style (Telex, Simple Telex, VNI or Telex + VNI) means you want to type Vietnamese, so TKey switches the keyboard to **VI** at once. You do not have to tap the EN/VI key as well.

<table>
<tr><td align="center" width="25%"><img src="docs/images/style-1-en-telex.jpg" width="170" alt="Settings and keyboard both in English, typing style Telex"><br><sub>1. Both in EN, style Telex</sub></td><td align="center" width="25%"><img src="docs/images/style-2-menu.jpg" width="170" alt="The Typing style menu"><br><sub>2. Open Typing style</sub></td><td align="center" width="25%"><img src="docs/images/style-3-vni-switches-to-vi.jpg" width="170" alt="VNI picked and the keyboard shows VI"><br><sub>3. Pick VNI: the keyboard shows VI</sub></td><td align="center" width="25%"><img src="docs/images/style-4-typing-vietnamese.jpg" width="170" alt="Typing Việt Nam with the VNI style"><br><sub>4. Type Vietnamese at once</sub></td></tr>
</table>

- The keyboard follows the setting, even while it is on screen.
- The typing style and the language stay two separate settings: you can go back to EN with one tap, and the style is kept for when you return to VI.
- Switching the keyboard to VI always types with the chosen style (Telex or VNI), as with Vietnamese input on a PC.
- Apps that hold a language (a language per app) are not affected.

## 🔄 Auto English/Vietnamese switching

The **Auto English/Vietnamese** switch in settings controls all automatic language switching while typing:

- **On:** the keyboard switches to English when you type an English word (for example type `ww` then a space) and switches back when needed. **5-second pause** temporarily stops this after you change language by hand.
- **Off:** the keyboard **never** changes language by itself. The Pause option is dimmed because it no longer does anything. In standard Telex style, `ww` then gives a single "w" (type `www` to get "ww").
- **English for web & email** is a separate setting: when on, web address and email fields always use English, regardless of the auto-switch switch.

## 📱 Platforms

- **Android:** under development and tested in real use.
- **iOS and macOS:** the matching folders in the repo are code inherited from Vikey and have **not been changed or tested by TKey**. I do not have a Mac or Linux machine, so I will try on friends’ iPhones when I can. Anyone with a device who wants to help is very welcome.

## 📥 Download and install

Download the APK from the Assets of the latest release on [Releases](../../releases). After installing, open your phone’s Settings, enable the TKey keyboard and select it as your active keyboard.

## 🛡️ Play Protect warnings

TKey is not on Google Play yet, so the first time you install it, Google Play Protect may show the screens below. This is normal for a new app that Play Protect has not seen before:

1. **App scan recommended:** Play Protect hasn’t seen the app before and offers to send the APK to Google for a security scan. Tap **Scan app**.
2. **This app looks safe:** after the scan, tap **Install**.

<p>
<img src="docs/images/play-protect-scan.jpg" width="260" alt="Play Protect asks to scan TKey">
<img src="docs/images/play-protect-safe.jpg" width="260" alt="Play Protect: this app looks safe">
</p>

You can also check for yourself: the source code is public in this repository, the APKs on Releases are built by GitHub Actions from it, and each one is signed with the key whose SHA-256 is listed below.

## 🐞 Feedback and bug reports

Open [Issues](../../issues/new) on GitHub (a GitHub account is needed). Please include the version (shown at the bottom of the TKey settings screen) and the steps to reproduce.

## 🙏 Credits and license

- Vikey, designed and built by Tony Dinh.
- OpenKey, by Tuyen Mai.
- TKey, an independent branch by Tuấn Nguyễn (@tuannvbg): Android development, with new features vibe-coded together with Perplexity AI.
- The source is under the **GPL-3.0** license; TKey is also released under GPL-3.0. See the `LICENSE` file.
- Hindi, Tamil and Belarusian were added in thanks to the founders of Perplexity AI (Aravind Srinivas, Denis Yarats, Johnny Ho and Andy Konwinski), whose roots include India and Belarus.

## 🔐 Official signature

All TKey APKs published on GitHub Releases are signed with the same key.

SHA-256: `60:EF:A6:9B:33:24:9F:DD:69:11:46:2B:F9:50:E9:AD:5B:92:EE:46:5E:91:65:A6:0B:6F:58:33:92:78:7E:A2`
