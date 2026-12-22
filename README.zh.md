# TKey

[🇻🇳 Tiếng Việt](README.vi.md) · [🇬🇧 English](README.md) · 🇨🇳 **中文** · [🇷🇺 Русский](README.ru.md)

**TKey** 是一款 Android 越南语输入法,是由 Tuấn Nguyễn([@tuannvbg](https://github.com/tuannvbg))制作的 [Vikey](https://vikey.app) 的**非官方**修改版。TKey 添加了 Vikey 目前还没有的日常功能,同时保留 Vikey 快速轻量的输入引擎。

## 🤝 TKey 与 Vikey

- **Vikey** 由 Tony Dinh 设计和开发,基于 Tuyen Mai 的开源项目 **OpenKey**。
- **TKey** 是 Tuấn Nguyễn 在 Vikey 基础上制作的修改版。下面列出的所有新功能均由 TKey 添加,**并非 Tony Dinh** 或原版 Vikey 所有。
- TKey 与 Vikey 的作者没有关联,也不会取代 Vikey。两个应用可以并排安装(TKey 使用独立的应用 ID `io.github.tuannvbg.tkey`)。
- 如果你想使用官方版本,请前往 [vikey.app](https://vikey.app) 使用 Vikey。

## 💡 为什么有 TKey

我每天都在用 Vikey,希望键盘上多几个功能:快速记笔记、查看刚复制过的内容、为常用短语设置快捷输入,以及表情符号建议。TKey 就是为了满足这些需求而做的。

## 🤖 用 vibe-coding 制作

TKey 是用 vibe-coding 做出来的:一位曾做过程序员、但不熟悉 Kotlin 的开发者负责提出想法和逻辑、在真机上测试并调试,代码由 [Perplexity AI](https://www.perplexity.ai) 编写,基于 Tony Dinh 的 Vikey。我鼓励大家尝试 vibe-coding,因为它说明 AI 越来越成熟;但做的人仍然需要测试,并对结果负责。

## ✨ 新增功能

| 功能 | 说明 |
|---|---|
| 😀 表情符号建议 | 输入词语时在建议栏显示表情符号(例如 "mưa" 得到 🌧,"xe hơi" 得到 🚗);点按即可插入到词语后面,或开启"用表情符号替换文字"直接替换原词 |
| 📝 笔记 | 保存、置顶、搜索、排序,可连续输入多条笔记,未保存退出时会提醒 |
| 📋 剪贴板历史 | 复制过的内容历史,可再次插入;敏感内容(密码)会被忽略 |
| ⚡ 快捷输入 | 输入缩写后按空格,替换为完整短语(例如 `vn` 变成 "Việt Nam");支持置顶、搜索、排序,删除前需确认 |
| 💾 导出和导入 | 将笔记和快捷输入备份为 JSON 文件;可合并为一个文件或分开保存;导入时合并并跳过重复项 |
| ⚙️ 设置按钮 | 在键盘上快速打开 TKey 设置 |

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

TKey 目前不在 Google Play 上,所以首次安装时 Google Play Protect 可能会显示下面的画面(截图为越南语界面)。对于 Play Protect 没见过的新应用,这是正常现象:

1. **扫描应用**(截图中为"Nên quét ứng dụng"):Play Protect 建议把 APK 发送给 Google 做安全扫描,点击**扫描应用**。
2. **此应用看起来很安全**(截图中为"Ứng dụng này có vẻ an toàn"):扫描后点击**安装**。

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
- TKey,由 Tuấn Nguyễn(@tuannvbg)制作的非官方修改版,与 Perplexity AI 一起用 vibe-coding 完成。
- 源代码采用 **GPL-3.0** 许可证;这个修改版同样以 GPL-3.0 发布。详见 `LICENSE` 文件。

## 🔐 官方签名

发布在 GitHub Releases 上的所有 TKey APK 都使用同一个密钥签名。

SHA-256: `60:EF:A6:9B:33:24:9F:DD:69:11:46:2B:F9:50:E9:AD:5B:92:EE:46:5E:91:65:A6:0B:6F:58:33:92:78:7E:A2`
