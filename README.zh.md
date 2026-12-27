# TKey

[🇻🇳 Tiếng Việt](README.vi.md) · [🇬🇧 English](README.md) · 🇨🇳 **中文** · [🇷🇺 Русский](README.ru.md) · [🇫🇷 Français](README.fr.md) · [🇩🇪 Deutsch](README.de.md) · [🇺🇦 Українська](README.uk.md) · [🇨🇿 Čeština](README.cs.md) · [🇯🇵 日本語](README.ja.md) · [🇰🇷 한국어](README.ko.md) · [🇰🇭 ខ្មែរ](README.km.md) · [🇱🇦 ລາວ](README.lo.md) · [🇮🇳 हिन्दी](README.hi.md) · [🇮🇳 தமிழ்](README.ta.md) · [🇧🇾 Беларуская](README.be.md)

> 🪟 在 Windows 上,国旗可能显示为字母(VN、GB)。用 [Flag Emoji for Windows Pro](https://github.com/tuannvbg/flag-emoji-for-windows-pro) 修复。

**TKey** 是一款 Android 越南语键盘，由 Tuấn Nguyễn（[@tuannvbg](https://github.com/tuannvbg)）基于 Tony Dinh 的 [Vikey](https://vikey.app) 开发独立分支，而 Vikey 又基于 Tuyen Mai 的 OpenKey。

基础来自 Vikey 与 OpenKey 团队：输入引擎、词语建议、语言模型、表情键盘、按输入框调整的布局以及 VI/EN 角标。2026 年 12 月，该团队完成了与 iOS 版的对齐，带来建议模型、键盘几何与配色、表情网格和越南语拼写检查。

TKey 始于 2026 年 12 月 20 日。首个行为补丁阻止了在开关关闭时自动切换到越南语；此后陆续加入笔记、快捷输入、词语学习、配色主题、Telex 之外的 VNI、打字课程、节日特效和 15 种界面语言，同时保留 Vikey 快速轻量的引擎。

<p align="center"><img src="docs/images/02-strip-emoji.jpg" width="300" alt="TKey"></p>

<p align="center">
  <img src="readme_images/style-1-en-telex.jpg" width="180" alt="English Telex">
  <img src="readme_images/style-2-menu.jpg" width="180" alt="Menu">
  <img src="readme_images/style-3-vni-switches-to-vi.jpg" width="180" alt="VNI switches to Vietnamese">
  <img src="readme_images/style-4-typing-vietnamese.jpg" width="180" alt="Typing Vietnamese">
</p>


✨ TKey 新增功能

- Telex、VNI 与 Telex + VNI，可选自动加声调
- 词语、短语和成语建议；学习你输入的词
- 10 种配色主题、数字行、单手模式、5 档键盘大小
- 笔记、剪贴板历史，以及支持 {date} {time} {clip} 的快捷输入
- 表情键盘、打字可视化与农历节日特效
- 越南语打字课程与 15 种界面语言

## 🤝 TKey 与 Vikey

- **Vikey** 由 Tony Dinh 设计和开发,基于 Tuyen Mai 的开源项目 **OpenKey**。
- **TKey** 是 Tuấn Nguyễn 在 Vikey 基础上建立的独立分支:Android 部分由 Tuấn Nguyễn 开发,新功能与 Perplexity AI 一起以 vibe-coding 方式完成。
- TKey 与 Vikey 的作者没有关联,也不会取代 Vikey。两个应用可以并排安装(TKey 使用独立的应用 ID `io.github.tuannvbg.tkey`)。
- 如果你想使用原版应用,请前往 [vikey.app](https://vikey.app) 使用 Vikey。

<!-- who-did-what -->

### 分工说明

可在 git 历史中自行验证：TKey 开始之前 Vikey 的最后一个提交是 `ccfce22`，其后的一切都是 TKey 的。

**继承自 Vikey**

- 支持 Telex 和 Simple Telex 的输入引擎
- 英/越自动切换，以及“网页、邮箱使用英语”
- 拼写检查、单词无效时恢复按键、新式声调位置（hoà/hòa）
- 单词建议、自动纠错、自动大写
- 按键震动，以及连按两次空格输入句号
- 处理 teencode、代码和俚语；支持双语搜索的表情面板

**TKey 新增**

- 笔记、剪贴板历史、文本快捷输入
- 建议栏上的表情、短语建议、已学单词、计算器、大小写与去声调工具
- VNI 和混合输入方式、输入练习、试打室、自动加帽子符号（实验性）
- 主题配色、数字行、开发者按键行、键盘大小、单手模式
- 空格键旁的按键（Vikey 只有“切换键盘”；TKey 增加句号、TKey 设置、笔记）、按键音效和打字手感
- 打字特效、季节特效、节日与烟花
- 关闭 TKey 的应用、按应用设置语言、JSON 导出与导入
- 15 种界面语言，无互联网权限

## 💡 为什么有 TKey

我每天都在用 Vikey,希望键盘上多几个功能:快速记笔记、查看刚复制过的内容、为常用短语设置快捷输入,以及表情符号建议。TKey 就是为了满足这些需求而做的。

## 🤖 用 vibe-coding 制作

TKey 是用 vibe-coding 做出来的:一位曾做过程序员、但不熟悉 Kotlin 的开发者负责提出想法和逻辑、在真机上测试并调试,代码由 [Perplexity AI](https://www.perplexity.ai) 编写,基于 Tony Dinh 的 Vikey。我鼓励大家尝试 vibe-coding,因为它说明 AI 越来越成熟;但做的人仍然需要测试,并对结果负责。

<!-- tested-on-real-phone -->

TKey 的每个功能在发布前都由 Tuấn Nguyễn 在真机上测试并自行调试；Perplexity AI 协助编写代码和文档。

## ✨ 新增功能

| 功能 | 说明 |
|---|---|
| 😀 表情符号 | 输入词语时在建议栏显示表情符号("mưa" 得到 🌧,"xe hơi" 得到 🚗),带搜索和分类的完整表情面板,以及可自定义词语与表情配对的"我的表情"。可选 Vikey 原版网格或大尺寸表情。 |
| 💬 短语建议 | 输入一个词后,建议栏会连同常跟在后面的词一起给出("bão" 得到 "bão táp"),点按即可一起输入。TKey 只在你的手机上学习常用词,并跳过密码、网址和邮箱输入框。你还可以添加自己的成语和短语。 |
| 📝 笔记 | 保存、置顶、搜索、排序,可连续输入多条笔记,未保存退出时会提醒。 |
| 📋 剪贴板历史 | 复制过的内容历史,可再次插入;敏感内容(密码)会被忽略。 |
| ⚡ 快捷输入 | 输入缩写后按空格,替换为完整短语(例如 `vn` 变成 "Việt Nam");支持置顶、搜索、排序,删除前需确认。 |
| 🎨 主题和数字行 | 十种彩色主题加"自动"(跟随浅色或深色模式),可选的字母上方数字行,以及建议栏上可选的齿轮按钮,一键打开 TKey 设置。 |
| 🚫 关闭 TKey 的应用 | 在你选定的应用里,键盘按键即所得:没有 Telex、没有建议、没有自动更正。适合 Termux 或游戏。 |
| 💾 导出和导入 | 将笔记、快捷输入、已学词语、你的表情和成语备份为 JSON 文件;导入时合并并跳过重复项。 |
| 🌐 15 种界面语言 | 设置、键盘面板和版本说明都会跟随你为 TKey 选择的语言。 |
| 🔒 没有联网权限 | TKey 不向 Android 申请联网(Internet)权限,因此你输入的内容无法离开设备。笔记、快捷输入和已学习的词只保存在手机上。你可以在 Android 设置 › 应用 › TKey › 权限 中自行查看。 |

<p align="center"><img src="docs/images/no-permissions.jpg" width="260" alt="Android 系统的 TKey 应用权限页面:没有已允许的权限,也没有被拒绝的权限。"><br><sub>Android 系统的 TKey 应用权限页面:没有已允许的权限,也没有被拒绝的权限。</sub></p>

<!-- tkey-news-1.0.42 -->
## 1.0.42 版新功能

可选择 Telex、VNI，或混合的 **Telex + VNI**（两种同时使用）。键盘上的一行文字会显示当前输入方式。在设置中选择输入方式时会切换到越南语，也可保留当前的 EN/VI 模式。

实验性选项 **自动闭合符号** 会自动闭合 iê、ươ、uô（tieng1 得到 tiếng），减少按键。即使它处于关闭状态，也可在试打室中试用，喜欢再打开。若尚不熟悉 Telex 或 VNI，请先学习课程。

## 🆕 1.0.42 版本更新

🎬 **演示视频**：[观看 TKey 1.0.42 完整体验与功能演示 (MP4, 04:43)](https://github.com/tuannvbg/TKey/releases/download/v1.0.42/G1REC_2026_1227_015903.mp4)

- **输入法切换与自适应状态**：快速切换 Telex、Simple Telex 1 & 2、VNI 和 Telex + VNI；键盘上方自适应状态栏。
- **越南语打字学习**：19 行交互式练习与实时按键指引，进入自动唤起键盘，退出自动恢复原输入法。
- **自动闭合声调测试室**：无需手动输入帽子声调即可练习复杂双元音（`tiếng`、`người`、`rượu`）；在 Telex 与 VNI 标签页间即时切换。
- **节日与盛大烟花**：18 个越南及世界节日，绚丽烟花盛宴、金色流光文字及 15 种语言节日祝福。
- **分节日状态栏控制**：为每个节日和季节独立开启或关闭输入法状态栏。

<p align="center"><img src="docs/images/16-festive-fireworks-2027.jpg" width="260" alt="TKey 2027 新年盛大烟花效果"><br><sub>TKey 节日烟花特效与多语言祝福。</sub></p>

<table>
<tr>
  <td align="center" width="25%"><img src="docs/images/17-learn-typing.jpg" width="180" alt="越南语打字学习"><br><sub>越南语打字学习</sub></td>
  <td align="center" width="25%"><img src="docs/images/18-room-trial-telex.jpg" width="180" alt="测试室 (Telex)"><br><sub>测试室 (Telex)</sub></td>
  <td align="center" width="25%"><img src="docs/images/19-room-trial-vni.jpg" width="180" alt="测试室 (VNI)"><br><sub>测试室 (VNI)</sub></td>
  <td align="center" width="25%"><img src="docs/images/20-typing-status-vni.jpg" width="180" alt="输入法状态与 VNI"><br><sub>输入法状态与 VNI</sub></td>
</tr>
</table>

## 🆕 1.0.41 新功能

- 建议栏上的快速计算器，错误提示通俗易懂。
- 针对选中文本的大小写和声调工具。
- 可为每个应用单独设置语言。
- 建议栏中的长文字横向滚动，长短语单元格可滑动查看，新增 NOTE 单元格。
- 「打字手感」滑块和开发者按键行。
- VNI 输入方式。

<p align="center"><img src="docs/images/15-vni-typing-style.jpg" width="260" alt="在「Typing style」中选择 VNI，与 Telex、Simple Telex 并列。"><br><sub>在「Typing style」中选择 VNI，与 Telex、Simple Telex 并列。</sub></p>

## 📸 截图

<table>
<tr><td align="center" width="33%"><img src="docs/images/01-telex.jpg" width="200" alt="Telex 输入"><br><sub>Telex 输入</sub></td><td align="center" width="33%"><img src="docs/images/02-strip-emoji.jpg" width="200" alt="建议栏中的表情"><br><sub>建议栏中的表情</sub></td><td align="center" width="33%"><img src="docs/images/03-emoji-panel.jpg" width="200" alt="表情面板"><br><sub>表情面板</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/03b-emoji-large.jpg" width="200" alt="大尺寸表情"><br><sub>大尺寸表情</sub></td><td align="center" width="33%"><img src="docs/images/04-my-emoji.jpg" width="200" alt="我的表情"><br><sub>我的表情</sub></td><td align="center" width="33%"><img src="docs/images/05-notes.jpg" width="200" alt="笔记"><br><sub>笔记</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/06-clipboard.jpg" width="200" alt="剪贴板"><br><sub>剪贴板</sub></td><td align="center" width="33%"><img src="docs/images/07-shortcuts.jpg" width="200" alt="快捷输入"><br><sub>快捷输入</sub></td><td align="center" width="33%"><img src="docs/images/08-themes.jpg" width="200" alt="主题"><br><sub>主题</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/09-apps-off.jpg" width="200" alt="关闭 TKey 的应用"><br><sub>关闭 TKey 的应用</sub></td><td align="center" width="33%"><img src="docs/images/10-phrases.jpg" width="200" alt="短语建议"><br><sub>短语建议</sub></td><td align="center" width="33%"><img src="docs/images/11-about-credits.jpg" width="200" alt="关于和致谢"><br><sub>关于和致谢</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/12-one-handed-left.jpg" width="200" alt="单手模式: 左"><br><sub>单手模式: 左</sub></td><td align="center" width="33%"><img src="docs/images/13-one-handed-right.jpg" width="200" alt="单手模式: 右"><br><sub>单手模式: 右</sub></td><td align="center" width="33%"><img src="docs/images/14-settings-keyboard.jpg" width="200" alt="按键声音 · 键盘大小 · 单手模式"><br><sub>按键声音 · 键盘大小 · 单手模式</sub></td></tr>
</table>

## 🌐 15 种界面语言

在 TKey 设置中选择语言。

<table>
<tr><td align="center" width="33%"><a href="README.vi.md"><img src="docs/images/lang-vi.jpg" width="200" alt="Tiếng Việt"></a><br><sub>🇻🇳 <a href="README.vi.md">Tiếng Việt</a></sub></td><td align="center" width="33%"><a href="README.md"><img src="docs/images/lang-en.jpg" width="200" alt="English"></a><br><sub>🇬🇧 <a href="README.md">English</a></sub></td><td align="center" width="33%"><a href="README.zh.md"><img src="docs/images/lang-zh.jpg" width="200" alt="中文"></a><br><sub>🇨🇳 <a href="README.zh.md">中文</a></sub></td></tr>
<tr><td align="center" width="33%"><a href="README.ru.md"><img src="docs/images/lang-ru.jpg" width="200" alt="Русский"></a><br><sub>🇷🇺 <a href="README.ru.md">Русский</a></sub></td><td align="center" width="33%"><a href="README.fr.md"><img src="docs/images/lang-fr.jpg" width="200" alt="Français"></a><br><sub>🇫🇷 <a href="README.fr.md">Français</a></sub></td><td align="center" width="33%"><a href="README.de.md"><img src="docs/images/lang-de.jpg" width="200" alt="Deutsch"></a><br><sub>🇩🇪 <a href="README.de.md">Deutsch</a></sub></td></tr>
<tr><td align="center" width="33%"><a href="README.uk.md"><img src="docs/images/lang-uk.jpg" width="200" alt="Українська"></a><br><sub>🇺🇦 <a href="README.uk.md">Українська</a></sub></td><td align="center" width="33%"><a href="README.cs.md"><img src="docs/images/lang-cs.jpg" width="200" alt="Čeština"></a><br><sub>🇨🇿 <a href="README.cs.md">Čeština</a></sub></td><td align="center" width="33%"><a href="README.ja.md"><img src="docs/images/lang-ja.jpg" width="200" alt="日本語"></a><br><sub>🇯🇵 <a href="README.ja.md">日本語</a></sub></td></tr>
<tr><td align="center" width="33%"><a href="README.ko.md"><img src="docs/images/lang-ko.jpg" width="200" alt="한국어"></a><br><sub>🇰🇷 <a href="README.ko.md">한국어</a></sub></td><td align="center" width="33%"><a href="README.km.md"><img src="docs/images/lang-km.jpg" width="200" alt="ខ្មែរ"></a><br><sub>🇰🇭 <a href="README.km.md">ខ្មែរ</a></sub></td><td align="center" width="33%"><a href="README.lo.md"><img src="docs/images/lang-lo.jpg" width="200" alt="ລາວ"></a><br><sub>🇱🇦 <a href="README.lo.md">ລາວ</a></sub></td></tr>
<tr><td align="center" width="33%"><a href="README.hi.md"><img src="docs/images/lang-hi.jpg" width="200" alt="हिन्दी"></a><br><sub>🇮🇳 <a href="README.hi.md">हिन्दी</a></sub></td><td align="center" width="33%"><a href="README.ta.md"><img src="docs/images/lang-ta.jpg" width="200" alt="தமிழ்"></a><br><sub>🇮🇳 <a href="README.ta.md">தமிழ்</a></sub></td><td align="center" width="33%"><a href="README.be.md"><img src="docs/images/lang-be.jpg" width="200" alt="Беларуская"></a><br><sub>🇧🇾 <a href="README.be.md">Беларуская</a></sub></td></tr>
</table>

## 🔄 英语/越南语自动切换

设置中的**英语/越南语自动切换**开关控制输入时的所有自动语言切换:

- **开启:** 当你输入英文单词时(例如输入 `ww` 再按空格),键盘自动切换到英语,需要时再切回来。**暂停 5 秒**选项会在你手动切换语言后暂时停止自动切换。
- **关闭:** 键盘**永远不会**自动切换语言。暂停选项会变灰,因为它不再起作用。此时按标准 Telex 方式,`ww` 只会得到一个 "w"(输入 `www` 才得到 "ww")。
- **网页、邮箱使用英语**是单独的设置:开启后,网址和邮箱输入框始终使用英语,不受自动切换开关影响。

## 📱 平台

- **Android:** 正在开发中,并在实际使用中测试。
- **iOS 和 macOS:** 仓库中对应的文件夹是继承自 Vikey 的代码,**TKey 尚未修改或测试**。我没有 Mac 或 Linux 设备,所以有机会时会在朋友的 iPhone 上试用。如果你有设备并愿意帮忙,非常欢迎。

## 📥 下载和安装

在 [Releases](../../releases) 页面最新版本的 Assets 中下载 APK。安装后,打开手机的"设置",启用 TKey 键盘并将其选为当前键盘。

## 🛡️ Play Protect 提示

TKey 目前不在 Google Play 上,所以首次安装时 Google Play Protect 可能会显示下面的画面。对于 Play Protect 没见过的新应用,这是正常现象:

1. **扫描应用**(截图中为"App scan recommended"):Play Protect 建议把 APK 发送给 Google 做安全扫描,点击**扫描应用**。
2. **此应用看起来很安全**(截图中为"This app looks safe"):扫描后点击**安装**。

<p>
<img src="docs/images/play-protect-scan.jpg" width="260" alt="Play Protect 建议扫描 TKey">
<img src="docs/images/play-protect-safe.jpg" width="260" alt="Play Protect:此应用看起来很安全">
</p>

你也可以自行核实:源代码在本仓库公开,Releases 里的 APK 由 GitHub Actions 根据本仓库构建,并用下方 SHA-256 对应的密钥签名。

## 🐞 反馈和报告问题

在 GitHub 上提交 [Issues](../../issues/new)(需要 GitHub 账号)。请注明版本号(位于 TKey 设置界面底部)和复现步骤。

## 🙏 致谢和许可证

- Vikey,由 Tony Dinh 设计和开发。
- OpenKey,作者 Tuyen Mai。
- TKey,Tuấn Nguyễn(@tuannvbg)的独立分支:负责 Android 开发,新功能与 Perplexity AI 一起以 vibe-coding 方式完成。
- 源代码采用 **GPL-3.0** 许可证;TKey 同样以 GPL-3.0 发布。详见 `LICENSE` 文件。
- 新增印地语、泰米尔语和白俄罗斯语,向 Perplexity AI 的创始人 Aravind Srinivas、Denis Yarats、Johnny Ho 和 Andy Konwinski 致谢,他们的根源与印度和白俄罗斯有关。

## 🔐 官方签名

发布在 GitHub Releases 上的所有 TKey APK 都使用同一把密钥签名。

SHA-256: `60:EF:A6:9B:33:24:9F:DD:69:11:46:2B:F9:50:E9:AD:5B:92:EE:46:5E:91:65:A6:0B:6F:58:33:92:78:7E:A2`
