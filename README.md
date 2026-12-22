# TKey

[🇻🇳 Tiếng Việt](README.vi.md) · 🇬🇧 **English** · [🇨🇳 中文](README.zh.md) · [🇷🇺 Русский](README.ru.md)

**TKey** is a Vietnamese keyboard for Android, an **unofficial** mod of [Vikey](https://vikey.app) made by Tuấn Nguyễn ([@tuannvbg](https://github.com/tuannvbg)). TKey adds everyday features Vikey does not have yet, while keeping Vikey's fast and light typing engine.

## 🤝 TKey and Vikey

- **Vikey** is designed and built by Tony Dinh, based on the open-source **OpenKey** project by Tuyen Mai.
- **TKey** is a mod by Tuấn Nguyễn on top of Vikey. All the new features below were added by TKey and are **not by Tony Dinh** or the original Vikey.
- TKey is not affiliated with the Vikey authors and does not replace Vikey. The two apps install side by side (TKey uses its own application ID, `io.github.tuannvbg.tkey`).
- If you want the official app, use Vikey at [vikey.app](https://vikey.app).

## 💡 Why TKey

I use Vikey every day and wanted a few more things right on the keyboard: quick notes, a look back at what I just copied, text shortcuts for phrases I use often, and emoji suggestions. TKey was made to meet exactly those needs.

## 🤖 Made by vibe-coding

TKey is vibe-coded: a former professional programmer who is new to Kotlin described the ideas and logic, tested on a real device and debugged, while [Perplexity AI](https://www.perplexity.ai) wrote the code, on top of Vikey by Tony Dinh. I encourage everyone to try vibe-coding, because it shows how much AI is improving, but the person building still has to test and take responsibility for the result.

## ✨ Added features

| Feature | Description |
|---|---|
| 😀 Emoji suggestions | Emoji suggested in the suggestion strip as you type a word (for example "mưa" gives 🌧, "xe hơi" gives 🚗); tap to insert after the word, or turn on "Replace word with emoji" to swap the word itself |
| 📝 Notes | Save, pin, search, sort, enter several notes in a row, warning when you leave unsaved |
| 📋 Clipboard history | History of what you copied so you can paste it again; sensitive content (passwords) is skipped |
| ⚡ Shortcuts | Type an abbreviation and press space to replace it with the full phrase (for example `vn` becomes "Việt Nam"); with pin, search, sort and delete with confirmation |
| 💾 Export and import | Back up notes and shortcuts to a JSON file; one shared file or one per kind; import merges and skips duplicates |
| ⚙️ Settings button | Open TKey settings quickly from the keyboard |

## 🔄 Auto English/Vietnamese switching

The **Auto English/Vietnamese** switch in settings controls all automatic language switching while typing:

- **On:** the keyboard switches to English when you type an English word (for example type `ww` then a space) and switches back when needed. **Pause for 5 seconds** temporarily stops this after you change language by hand.
- **Off:** the keyboard **never** changes language by itself. The Pause option is dimmed because it no longer does anything. In standard Telex style, `ww` then gives a single "w" (type `www` to get "ww").
- **English for web, email** is a separate setting: when on, web address and email fields always use English, regardless of the auto-switch switch.

## 📱 Platforms

- **Android:** under development and tested in real use.
- **iOS and macOS:** the matching folders in the repo are code inherited from Vikey and have **not been changed or tested by TKey**. I do not have a Mac or Linux machine, so I will try on friends' iPhones when I can. Anyone with a device who wants to help is very welcome.

## 📥 Download and install

Download the APK from the Assets of the latest release on [Releases](../../releases). After installing, open your phone's Settings, enable the TKey keyboard and select it as your active keyboard.

## 🛡️ Play Protect warnings

TKey is not on Google Play yet, so the first time you install it, Google Play Protect may show the screens below (shown here in Vietnamese). This is normal for a new app that Play Protect has not seen before:

1. **Scan app** ("Nên quét ứng dụng"): Play Protect offers to send the APK to Google for a security scan. Tap **Scan app**.
2. **This app looks safe** ("Ứng dụng này có vẻ an toàn"): after the scan, tap **Install**.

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
- TKey, an unofficial mod by Tuấn Nguyễn (@tuannvbg), vibe-coded with Perplexity AI.
- The source is under the **GPL-3.0** license; this mod is also released under GPL-3.0. See the `LICENSE` file.

## 🔐 Official signature

All TKey APKs published on GitHub Releases are signed with the same key.

SHA-256: `60:EF:A6:9B:33:24:9F:DD:69:11:46:2B:F9:50:E9:AD:5B:92:EE:46:5E:91:65:A6:0B:6F:58:33:92:78:7E:A2`
