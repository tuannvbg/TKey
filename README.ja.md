# TKey

[🇻🇳 Tiếng Việt](README.vi.md) · [🇬🇧 English](README.md) · [🇨🇳 中文](README.zh.md) · [🇷🇺 Русский](README.ru.md) · [🇫🇷 Français](README.fr.md) · [🇩🇪 Deutsch](README.de.md) · [🇺🇦 Українська](README.uk.md) · [🇨🇿 Čeština](README.cs.md) · 🇯🇵 **日本語** · [🇰🇷 한국어](README.ko.md) · [🇰🇭 ខ្មែរ](README.km.md) · [🇱🇦 ລາວ](README.lo.md) · [🇮🇳 हिन्दी](README.hi.md) · [🇮🇳 தமிழ்](README.ta.md) · [🇧🇾 Беларуская](README.be.md)

> 🪟 Windows では国旗が文字(VN、GB)で表示されることがあります。[Flag Emoji for Windows Pro](https://github.com/tuannvbg/flag-emoji-for-windows-pro) で修正できます。

**TKey** は Android 向けベトナム語キーボードで、Tony Dinh の [Vikey](https://vikey.app)（さらに Tuyen Mai の OpenKey を基にする）を土台にした Tuấn Nguyễn（[@tuannvbg](https://github.com/tuannvbg)）の独立ブランチです。

土台は Vikey と OpenKey のチームによるものです。入力エンジン、単語候補、言語モデル、絵文字キーボード、入力欄に応じたレイアウト、VI/EN の切り替え。2026 年 12 月、同チームは iOS 版との整合を完了し、候補モデル、キーボードの寸法と配色、絵文字グリッド、ベトナム語の綴り検査を取り込みました。

TKey は 2026 年 12 月 20 日に始まりました。最初の動作修正はスイッチが切れているときのベトナム語への自動切り替えを止めるもので、その後メモ、定型入力、単語学習、配色テーマ、Telex に加えて VNI、タイピング練習、祭事エフェクト、15 言語の画面を追加し、Vikey の高速で軽いエンジンはそのまま保っています。

<p align="center"><img src="docs/images/02-strip-emoji.jpg" width="300" alt="TKey"></p>

<p align="center">
  <img src="readme_images/style-1-en-telex.jpg" width="180" alt="English Telex">
  <img src="readme_images/style-2-menu.jpg" width="180" alt="Menu">
  <img src="readme_images/style-3-vni-switches-to-vi.jpg" width="180" alt="VNI switches to Vietnamese">
  <img src="readme_images/style-4-typing-vietnamese.jpg" width="180" alt="Typing Vietnamese">
</p>


✨ TKey が加える機能

- Telex、VNI、Telex + VNI、任意の自動声調
- 単語・フレーズ・慣用句の候補、入力した単語の学習
- 10 種類のカラーテーマ、数字列、片手モード、5 段階のキーボードサイズ
- メモ、クリップボード履歴、{date} {time} {clip} 付きの定型入力
- 絵文字キーボード、入力エフェクト、旧暦の祭事エフェクト
- ベトナム語タイピング練習と 15 言語のインターフェース

## 🤝 TKey と Vikey

- **Vikey** は Tony Dinh が設計・開発したもので、Tuyen Mai のオープンソースプロジェクト **OpenKey** をベースにしています。
- **TKey** は Tuấn Nguyễn による Vikey ベースの独立ブランチです。Android 版の開発は Tuấn Nguyễn が行い、新機能は Perplexity AI と一緒に vibe-coding で作りました。
- TKey は Vikey の作者とは関係がなく、Vikey の代わりでもありません。2 つのアプリは並べてインストールできます(TKey は独自のアプリ ID `io.github.tuannvbg.tkey` を使います)。
- オリジナルのアプリが必要な場合は、[vikey.app](https://vikey.app) の Vikey をご利用ください。

<!-- who-did-what -->

### 役割分担

git の履歴で確認できます。TKey が始まる前の Vikey の最後のコミットは `ccfce22` で、それ以降はすべて TKey のものです。

**Vikey から引き継いだもの**

- Telex と Simple Telex に対応した入力エンジン
- 英語/ベトナム語の自動切り替えと「Web・メールは英語」
- スペルチェック、無効な語でのキー復元、新式の声調位置（hoà/hòa）
- 単語候補、自動修正、自動大文字化
- キー入力の振動とスペース2回でピリオド
- teencode・コード・スラングの処理、2言語検索対応の絵文字パネル

**TKey が追加したもの**

- メモ、クリップボード履歴、テキストショートカット
- 候補バーの絵文字、フレーズ候補、学習した単語、電卓、大文字/小文字と声調記号の変換ツール
- VNI と混合の入力方式、入力レッスン、練習ルーム、自動サーカムフレックス（試験的）
- テーマ、数字行、開発者向けキー行、キーサイズ、片手モード
- スペースキー横のキー（Vikey は「キーボード切替」のみ。TKey はピリオド、TKey 設定、メモを追加）、キー音と打鍵感
- 入力エフェクト、季節エフェクト、祭りと花火
- TKey をオフにするアプリ、アプリごとの言語、JSON のエクスポートとインポート
- 15 のインターフェース言語、インターネット権限なし

## 💡 TKey を作った理由

私は毎日 Vikey を使っていて、キーボード上でもう少し欲しいものがありました。すぐ書けるメモ、さっきコピーした内容の確認、よく使う文のショートカット、絵文字の候補です。TKey はまさにその要望のために作りました。

## 🤖 vibe-coding で作りました

TKey は vibe-coding で作られています。元プロのプログラマーで Kotlin は初心者の人がアイデアとロジックを説明し、実機でテストしてデバッグし、コードは [Perplexity AI](https://www.perplexity.ai) が Tony Dinh の Vikey をベースに書きました。AI がどれだけ進歩しているかが分かるので、ぜひ vibe-coding を試してほしいと思います。ただし、作る人がテストして結果に責任を持つ必要があります。

<!-- tested-on-real-phone -->

TKey の機能はすべて、公開前に Tuấn Nguyễn が実機でテストしデバッグしています。Perplexity AI はコードとドキュメントの作成を支援しています。

## ✨ 追加した機能

| 機能 | 説明 |
|---|---|
| 😀 絵文字 | 単語を入力すると候補バーに絵文字が出ます("mưa" → 🌧、"xe hơi" → 🚗)。検索とカテゴリ付きの絵文字パネル、単語と絵文字を自分で組み合わせる「マイ絵文字」もあります。Vikey 本来のグリッドか大きな絵文字を選べます。 |
| 💬 フレーズ候補 | 単語の直後に、続きやすい単語と一緒に候補が出ます("bão" → "bão táp")。タップで両方を入力できます。TKey はよく使う単語を端末内だけで学習し、パスワード、Web、メールの欄は対象外です。自分の慣用句やフレーズも追加できます。 |
| 📝 メモ | 保存、ピン留め、検索、並べ替え、続けて複数のメモを入力、未保存で閉じるときの警告。 |
| 📋 クリップボード履歴 | コピーした内容の履歴からもう一度貼り付けられます。パスワードなどの機密内容は対象外です。 |
| ⚡ ショートカット | 略語を入力してスペースを押すと完全な文に置き換わります(例:`vn` が "Việt Nam" に)。ピン留め、検索、並べ替え、確認付き削除に対応。 |
| 🎨 テーマと数字行 | 10 色のテーマと「自動」(ライト/ダークに追従)、文字キーの上に出せる数字行、候補バーから 1 タップで TKey の設定を開ける歯車(任意)。 |
| 🚫 TKey をオフにするアプリ | 選んだアプリでは、押したキーがそのまま入力されます。Telex も候補も自動修正もありません。Termux やゲームに便利です。 |
| 💾 エクスポートとインポート | メモ、ショートカット、学習した単語、マイ絵文字、慣用句を JSON ファイルにバックアップできます。インポートは統合され、重複は除かれます。 |
| 🌐 15 の表示言語 | 設定、キーボードのパネル、ビルドノートは TKey で選んだ言語に従います。 |
| 🔒 インターネット権限なし | TKey は Android にインターネット権限を要求しないため、入力した内容が端末の外へ出ることはありません。メモ、ショートカット、学習した単語は端末内にのみ保存されます。Android の設定 › アプリ › TKey › 権限で確認できます。 |

<p align="center"><img src="docs/images/no-permissions.jpg" width="260" alt="Android の TKey のアプリの権限画面:許可された権限も拒否された権限もありません。"><br><sub>Android の TKey のアプリの権限画面:許可された権限も拒否された権限もありません。</sub></p>

<!-- tkey-news-1.0.42 -->
## 1.0.42 の新機能

Telex、VNI、または両方を同時に使える **Telex + VNI** を選べます。キーボードの 1 行に現在の入力方式が表示されます。設定で入力方式を選ぶとベトナム語に切り替わりますが、現在の EN/VI モードを維持することもできます。

試験的な **自動で記号を閉じる** は iê、ươ、uô を自動で閉じます（tieng1 で tiếng）。オフのままでもお試し部屋で試せて、気に入ったらオンにします。Telex や VNI がまだ分からない場合は、まず学習レッスンから始めてください。

## 🆕 1.0.42 の新機能

🎬 **紹介動画**: [TKey 1.0.42 の機能と使い方の全編動画を見る (MP4, 04:43)](https://github.com/tuannvbg/TKey/releases/download/v1.0.42/G1REC_2026_1227_015903.mp4)

- **入力方式スイッチャーと適応型ステータス**: Telex、Simple Telex 1 & 2、VNI、Telex + VNI のクイックメニュー；キーボード上部の適応型ステータス表示。
- **ベトナム語入力の練習**: 19 行のインタラクティブな練習とキーガイド、自動キーボード起動、終了時の入力方式自動復元。
- **自動アクセント試用ルーム**: 複雑な二重母音（`tiếng`、`người`、`rượu`）を自動で入力；Telex と VNI タブを即座に切り替え。
- **祝祭と豪華な花火**: ベトナムおよび世界の18の祝祭、きらめく花火と黄金の光、15言語の祝辞。
- **祝祭ごとのステータス表示設定**: 各祝祭や季節ごとにステータス行の表示を個別に切り替え可能。

<p align="center"><img src="docs/images/16-festive-fireworks-2027.jpg" width="260" alt="TKey 2027年新年花火エフェクト"><br><sub>TKey の花火エフェクトとお祝いメッセージ。</sub></p>

<table>
<tr>
  <td align="center" width="25%"><img src="docs/images/17-learn-typing.jpg" width="180" alt="入力練習"><br><sub>入力練習</sub></td>
  <td align="center" width="25%"><img src="docs/images/18-room-trial-telex.jpg" width="180" alt="試用ルーム (Telex)"><br><sub>試用ルーム (Telex)</sub></td>
  <td align="center" width="25%"><img src="docs/images/19-room-trial-vni.jpg" width="180" alt="試用ルーム (VNI)"><br><sub>試用ルーム (VNI)</sub></td>
  <td align="center" width="25%"><img src="docs/images/20-typing-status-vni.jpg" width="180" alt="ステータスと VNI"><br><sub>ステータスと VNI</sub></td>
</tr>
</table>

## 🆕 1.0.41 の新機能

- 候補バーのクイック電卓。分かりやすいエラーメッセージ付き。
- 選択したテキスト用の大文字小文字・アクセント変換ツール。
- アプリごとに言語を設定。
- バーの長い文字は横にスクロールし、長いフレーズのセルもスライド。NOTE セルを追加。
- 「入力感」スライダーと開発者向けキー行。
- VNI 入力方式。

<p align="center"><img src="docs/images/15-vni-typing-style.jpg" width="260" alt="「Typing style」で VNI を選択（Telex、Simple Telex と並んでいます）。"><br><sub>「Typing style」で VNI を選択（Telex、Simple Telex と並んでいます）。</sub></p>

## 📸 スクリーンショット

<table>
<tr><td align="center" width="33%"><img src="docs/images/01-telex.jpg" width="200" alt="Telex 入力"><br><sub>Telex 入力</sub></td><td align="center" width="33%"><img src="docs/images/02-strip-emoji.jpg" width="200" alt="候補バーの絵文字"><br><sub>候補バーの絵文字</sub></td><td align="center" width="33%"><img src="docs/images/03-emoji-panel.jpg" width="200" alt="絵文字パネル"><br><sub>絵文字パネル</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/03b-emoji-large.jpg" width="200" alt="大きな絵文字"><br><sub>大きな絵文字</sub></td><td align="center" width="33%"><img src="docs/images/04-my-emoji.jpg" width="200" alt="マイ絵文字"><br><sub>マイ絵文字</sub></td><td align="center" width="33%"><img src="docs/images/05-notes.jpg" width="200" alt="メモ"><br><sub>メモ</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/06-clipboard.jpg" width="200" alt="クリップボード"><br><sub>クリップボード</sub></td><td align="center" width="33%"><img src="docs/images/07-shortcuts.jpg" width="200" alt="ショートカット"><br><sub>ショートカット</sub></td><td align="center" width="33%"><img src="docs/images/08-themes.jpg" width="200" alt="テーマ"><br><sub>テーマ</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/09-apps-off.jpg" width="200" alt="TKey をオフにするアプリ"><br><sub>TKey をオフにするアプリ</sub></td><td align="center" width="33%"><img src="docs/images/10-phrases.jpg" width="200" alt="フレーズ候補"><br><sub>フレーズ候補</sub></td><td align="center" width="33%"><img src="docs/images/11-about-credits.jpg" width="200" alt="概要とクレジット"><br><sub>概要とクレジット</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/12-one-handed-left.jpg" width="200" alt="片手モード: 左"><br><sub>片手モード: 左</sub></td><td align="center" width="33%"><img src="docs/images/13-one-handed-right.jpg" width="200" alt="片手モード: 右"><br><sub>片手モード: 右</sub></td><td align="center" width="33%"><img src="docs/images/14-settings-keyboard.jpg" width="200" alt="キー操作音 · キーボードのサイズ · 片手モード"><br><sub>キー操作音 · キーボードのサイズ · 片手モード</sub></td></tr>
</table>

## 🌐 15 の表示言語

TKey の言語は設定で選べます。

<table>
<tr><td align="center" width="33%"><a href="README.vi.md"><img src="docs/images/lang-vi.jpg" width="200" alt="Tiếng Việt"></a><br><sub>🇻🇳 <a href="README.vi.md">Tiếng Việt</a></sub></td><td align="center" width="33%"><a href="README.md"><img src="docs/images/lang-en.jpg" width="200" alt="English"></a><br><sub>🇬🇧 <a href="README.md">English</a></sub></td><td align="center" width="33%"><a href="README.zh.md"><img src="docs/images/lang-zh.jpg" width="200" alt="中文"></a><br><sub>🇨🇳 <a href="README.zh.md">中文</a></sub></td></tr>
<tr><td align="center" width="33%"><a href="README.ru.md"><img src="docs/images/lang-ru.jpg" width="200" alt="Русский"></a><br><sub>🇷🇺 <a href="README.ru.md">Русский</a></sub></td><td align="center" width="33%"><a href="README.fr.md"><img src="docs/images/lang-fr.jpg" width="200" alt="Français"></a><br><sub>🇫🇷 <a href="README.fr.md">Français</a></sub></td><td align="center" width="33%"><a href="README.de.md"><img src="docs/images/lang-de.jpg" width="200" alt="Deutsch"></a><br><sub>🇩🇪 <a href="README.de.md">Deutsch</a></sub></td></tr>
<tr><td align="center" width="33%"><a href="README.uk.md"><img src="docs/images/lang-uk.jpg" width="200" alt="Українська"></a><br><sub>🇺🇦 <a href="README.uk.md">Українська</a></sub></td><td align="center" width="33%"><a href="README.cs.md"><img src="docs/images/lang-cs.jpg" width="200" alt="Čeština"></a><br><sub>🇨🇿 <a href="README.cs.md">Čeština</a></sub></td><td align="center" width="33%"><a href="README.ja.md"><img src="docs/images/lang-ja.jpg" width="200" alt="日本語"></a><br><sub>🇯🇵 <a href="README.ja.md">日本語</a></sub></td></tr>
<tr><td align="center" width="33%"><a href="README.ko.md"><img src="docs/images/lang-ko.jpg" width="200" alt="한국어"></a><br><sub>🇰🇷 <a href="README.ko.md">한국어</a></sub></td><td align="center" width="33%"><a href="README.km.md"><img src="docs/images/lang-km.jpg" width="200" alt="ខ្មែរ"></a><br><sub>🇰🇭 <a href="README.km.md">ខ្មែរ</a></sub></td><td align="center" width="33%"><a href="README.lo.md"><img src="docs/images/lang-lo.jpg" width="200" alt="ລາວ"></a><br><sub>🇱🇦 <a href="README.lo.md">ລາວ</a></sub></td></tr>
<tr><td align="center" width="33%"><a href="README.hi.md"><img src="docs/images/lang-hi.jpg" width="200" alt="हिन्दी"></a><br><sub>🇮🇳 <a href="README.hi.md">हिन्दी</a></sub></td><td align="center" width="33%"><a href="README.ta.md"><img src="docs/images/lang-ta.jpg" width="200" alt="தமிழ்"></a><br><sub>🇮🇳 <a href="README.ta.md">தமிழ்</a></sub></td><td align="center" width="33%"><a href="README.be.md"><img src="docs/images/lang-be.jpg" width="200" alt="Беларуская"></a><br><sub>🇧🇾 <a href="README.be.md">Беларуская</a></sub></td></tr>
</table>

## 🔄 英語/ベトナム語の自動切り替え

設定の**自動切り替え**スイッチは、入力中の言語の自動切り替えをすべて制御します。

- **オン:** 英単語を入力する(例:`ww` を入力してスペース)とキーボードが英語に切り替わり、必要に応じて戻ります。**5 秒間の一時停止**は、手動で言語を変えた後にこの動作を一時的に止めます。
- **オフ:** キーボードは自分から言語を**一切**切り替えません。一時停止の項目は効果がなくなるので薄く表示されます。標準の Telex では `ww` は "w" 1 文字になります("ww" にするには `www` と入力)。
- **ウェブとメールでは英語**は別の設定です。オンにすると、Web アドレスとメールの入力欄では自動切り替えスイッチに関係なく常に英語になります。

## 📱 対応プラットフォーム

- **Android:** 開発中で、実際の利用でテストしています。
- **iOS と macOS:** リポジトリ内の対応フォルダは Vikey から受け継いだコードで、TKey では**変更もテストもしていません**。Mac や Linux を持っていないので、機会があれば友人の iPhone で試します。デバイスをお持ちで協力していただける方を歓迎します。

## 📥 ダウンロードとインストール

[Releases](../../releases) の最新リリースの Assets から APK をダウンロードします。インストール後、スマートフォンの設定で TKey キーボードを有効にし、使用中のキーボードに選択してください。

## 🛡️ Play プロテクトの警告

TKey はまだ Google Play にないため、初回インストール時に Google Play プロテクトが下の画面を表示することがあります。Play プロテクトがまだ知らない新しいアプリでは普通のことです。

1. **アプリをスキャン**(画像では "App scan recommended"):Play プロテクトが APK を Google に送ってセキュリティスキャンすることを提案します。**アプリをスキャン**をタップします。
2. **このアプリは安全そうです**(画像では "This app looks safe"):スキャン後に**インストール**をタップします。

<p>
<img src="docs/images/play-protect-scan.jpg" width="260" alt="Play プロテクトが TKey のスキャンを提案">
<img src="docs/images/play-protect-safe.jpg" width="260" alt="Play プロテクト:このアプリは安全そうです">
</p>

ご自身で確認することもできます。ソースコードはこのリポジトリで公開されており、Releases の APK はそれをもとに GitHub Actions がビルドし、下に記載した SHA-256 の鍵で署名されています。

## 🐞 フィードバックと不具合報告

GitHub で [Issues](../../issues/new) を開いてください(GitHub アカウントが必要です)。バージョン(TKey の設定画面の下部に表示)と再現手順を書いてください。

## 🙏 クレジットとライセンス

- Vikey:Tony Dinh が設計・開発。
- OpenKey:Tuyen Mai。
- TKey:Tuấn Nguyễn(@tuannvbg)による独立ブランチ。Android 開発を担当し、新機能は Perplexity AI と一緒に vibe-coding で作成。
- ソースコードは **GPL-3.0** ライセンスです。TKey も GPL-3.0 で公開されています。`LICENSE` ファイルをご覧ください。
- ヒンディー語、タミル語、ベラルーシ語は、Perplexity AI の創業者(Aravind Srinivas、Denis Yarats、Johnny Ho、Andy Konwinski)への感謝として追加しました。彼らのルーツにはインドとベラルーシが含まれます。

## 🔐 公式署名

GitHub Releases で公開されているすべての TKey の APK は、同じ鍵で署名されています。

SHA-256: `60:EF:A6:9B:33:24:9F:DD:69:11:46:2B:F9:50:E9:AD:5B:92:EE:46:5E:91:65:A6:0B:6F:58:33:92:78:7E:A2`
