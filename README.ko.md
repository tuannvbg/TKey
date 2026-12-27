# TKey

[🇻🇳 Tiếng Việt](README.vi.md) · [🇬🇧 English](README.md) · [🇨🇳 中文](README.zh.md) · [🇷🇺 Русский](README.ru.md) · [🇫🇷 Français](README.fr.md) · [🇩🇪 Deutsch](README.de.md) · [🇺🇦 Українська](README.uk.md) · [🇨🇿 Čeština](README.cs.md) · [🇯🇵 日本語](README.ja.md) · 🇰🇷 **한국어** · [🇰🇭 ខ្មែរ](README.km.md) · [🇱🇦 ລາວ](README.lo.md) · [🇮🇳 हिन्दी](README.hi.md) · [🇮🇳 தமிழ்](README.ta.md) · [🇧🇾 Беларуская](README.be.md)

> 🪟 Windows에서는 국기가 글자(VN, GB)로 보일 수 있습니다. [Flag Emoji for Windows Pro](https://github.com/tuannvbg/flag-emoji-for-windows-pro)로 해결하세요.

**TKey**는 Android용 베트남어 키보드로, Tony Dinh의 [Vikey](https://vikey.app)(이는 다시 Tuyen Mai의 OpenKey 기반)를 바탕으로 Tuấn Nguyễn([@tuannvbg](https://github.com/tuannvbg))이 만든 독립 브랜치입니다.

기반은 Vikey와 OpenKey 팀이 만들었습니다. 입력 엔진, 단어 추천, 언어 모델, 이모지 키보드, 입력란에 맞춘 배치, VI/EN 전환. 2026년 12월 이 팀은 iOS 버전과의 정합을 마치며 추천 모델, 키보드 구조와 색상, 이모지 격자, 베트남어 맞춤법 검사를 가져왔습니다.

TKey는 2026년 12월 20일에 시작되었습니다. 첫 동작 수정은 스위치가 꺼져 있을 때 베트남어로 자동 전환되지 않게 하는 것이었고, 이후 메모, 약어, 단어 학습, 색상 테마, Telex에 더한 VNI, 타자 연습, 명절 효과, 15개 언어 화면을 더하면서 Vikey의 빠르고 가벼운 엔진은 그대로 유지했습니다.

<p align="center"><img src="docs/images/02-strip-emoji.jpg" width="300" alt="TKey"></p>

<p align="center">
  <img src="readme_images/style-1-en-telex.jpg" width="180" alt="English Telex">
  <img src="readme_images/style-2-menu.jpg" width="180" alt="Menu">
  <img src="readme_images/style-3-vni-switches-to-vi.jpg" width="180" alt="VNI switches to Vietnamese">
  <img src="readme_images/style-4-typing-vietnamese.jpg" width="180" alt="Typing Vietnamese">
</p>


✨ TKey가 더한 기능

- Telex, VNI, Telex + VNI 및 선택적 자동 성조
- 단어·구·관용구 추천, 입력한 단어 학습
- 10가지 색상 테마, 숫자 줄, 한손 모드, 5단계 키보드 크기
- 메모, 클립보드 기록, {date} {time} {clip} 약어
- 이모지 키보드, 타이핑 효과, 음력 명절 효과
- 베트남어 타자 연습과 15개 언어 인터페이스

## 🤝 TKey와 Vikey

- **Vikey**는 Tony Dinh이 설계하고 개발했으며, Tuyen Mai의 오픈 소스 프로젝트 **OpenKey**를 기반으로 합니다.
- **TKey**는 Tuấn Nguyễn이 Vikey를 기반으로 만든 독립 분기입니다. Android 개발은 Tuấn Nguyễn이 맡았고, 새 기능은 Perplexity AI와 함께 vibe-coding으로 만들었습니다.
- TKey는 Vikey 저자들과 관련이 없으며 Vikey를 대체하지 않습니다. 두 앱은 나란히 설치할 수 있습니다(TKey는 자체 앱 ID `io.github.tuannvbg.tkey`를 사용합니다).
- 원본 앱을 원하시면 [vikey.app](https://vikey.app)의 Vikey를 사용하세요.

<!-- who-did-what -->

### 누가 무엇을 만들었나

git 기록에서 직접 확인할 수 있습니다. TKey가 시작되기 전 Vikey의 마지막 커밋은 `ccfce22`이며, 그 이후는 모두 TKey의 것입니다.

**Vikey에서 물려받은 것**

- Telex와 Simple Telex를 지원하는 입력 엔진
- 영어/베트남어 자동 전환과 “웹·이메일은 영어”
- 맞춤법 검사, 잘못된 단어일 때 키 복원, 새 성조 위치(hoà/hòa)
- 단어 추천, 자동 수정, 자동 대문자
- 입력 진동과 스페이스 두 번으로 마침표
- teencode·코드·속어 처리, 두 언어 검색을 지원하는 이모지 패널

**TKey가 추가한 것**

- 메모, 클립보드 기록, 텍스트 단축 입력
- 추천 바의 이모지, 구절 추천, 학습한 단어, 계산기, 대소문자 및 성조 기호 도구
- VNI 및 혼합 입력 방식, 입력 학습, 연습실, 자동 곡절 부호(실험적)
- 테마, 숫자 줄, 개발자 키 줄, 키 크기, 한 손 모드
- 스페이스 바 옆 키(Vikey는 “키보드 전환”만 있었고, TKey는 마침표, TKey 설정, 메모를 추가), 키 소리와 타자감
- 입력 효과, 계절 효과, 축제와 불꽃놀이
- TKey를 끄는 앱, 앱별 언어, JSON 내보내기와 가져오기
- 15개 인터페이스 언어, 인터넷 권한 없음

## 💡 TKey를 만든 이유

저는 매일 Vikey를 쓰면서 키보드에서 몇 가지가 더 있었으면 했습니다. 빠른 메모, 방금 복사한 내용 다시 보기, 자주 쓰는 문구의 단축 입력, 이모지 추천입니다. TKey는 바로 그 필요를 위해 만들었습니다.

## 🤖 vibe-coding으로 만들었습니다

TKey는 vibe-coding으로 만들어졌습니다. 전직 프로 프로그래머이지만 Kotlin은 처음인 사람이 아이디어와 로직을 설명하고, 실제 기기에서 테스트하고 디버깅했으며, 코드는 [Perplexity AI](https://www.perplexity.ai)가 Tony Dinh의 Vikey를 바탕으로 작성했습니다. AI가 얼마나 좋아지고 있는지 보여 주므로 누구나 vibe-coding을 해 보기를 권하지만, 만드는 사람이 직접 테스트하고 결과에 책임을 져야 합니다.

<!-- tested-on-real-phone -->

TKey의 모든 기능은 출시 전에 Tuấn Nguyễn이 실제 휴대폰에서 테스트하고 직접 디버깅합니다. Perplexity AI는 코드와 문서 작성을 돕습니다.

## ✨ 추가된 기능

| 기능 | 설명 |
|---|---|
| 😀 이모지 | 단어를 입력하면 추천 바에 이모지가 나타납니다("mưa" → 🌧, "xe hơi" → 🚗). 검색과 카테고리가 있는 전체 이모지 패널, 단어와 이모지를 직접 짝지어 두는 "내 이모지"도 있습니다. Vikey 원래 격자나 큰 이모지를 고를 수 있습니다. |
| 💬 구절 추천 | 단어 바로 뒤에 자주 이어지는 단어와 함께 추천합니다("bão" → "bão táp"). 탭하면 둘 다 입력됩니다. TKey는 자주 쓰는 단어를 휴대폰 안에서만 학습하며 비밀번호, 웹, 이메일 입력란은 건너뜁니다. 나만의 관용구와 구절도 추가할 수 있습니다. |
| 📝 메모 | 저장, 고정, 검색, 정렬, 여러 메모 연속 입력, 저장하지 않고 나갈 때 경고. |
| 📋 클립보드 기록 | 복사한 내용의 기록에서 다시 붙여 넣을 수 있습니다. 비밀번호 같은 민감한 내용은 제외됩니다. |
| ⚡ 단축 입력 | 줄임말을 입력하고 스페이스를 누르면 전체 문구로 바뀝니다(예: `vn` → "Việt Nam"). 고정, 검색, 정렬, 확인 후 삭제를 지원합니다. |
| 🎨 테마와 숫자 줄 | 10가지 색상 테마와 "자동"(밝은/어두운 모드를 따름), 글자 위의 선택형 숫자 줄, 추천 바에서 한 번에 TKey 설정을 여는 선택형 톱니바퀴. |
| 🚫 TKey를 끄는 앱 | 선택한 앱에서는 누른 키가 그대로 입력됩니다. Telex, 추천, 자동 고침이 없습니다. Termux나 게임에 좋습니다. |
| 💾 내보내기와 가져오기 | 메모, 단축 입력, 학습한 단어, 내 이모지, 관용구를 JSON 파일로 백업합니다. 가져오기는 병합하고 중복은 건너뜁니다. |
| 🌐 15개 표시 언어 | 설정, 키보드 패널, 빌드 노트가 TKey에서 고른 언어를 따릅니다. |
| 🔒 인터넷 권한 없음 | TKey는 Android에 인터넷 권한을 요청하지 않으므로 입력한 내용이 기기 밖으로 나갈 수 없습니다. 메모, 단축어, 학습한 단어는 휴대폰에만 저장됩니다. Android 설정 › 앱 › TKey › 권한에서 직접 확인할 수 있습니다. |

<p align="center"><img src="docs/images/no-permissions.jpg" width="260" alt="Android의 TKey 앱 권한 화면: 허용된 권한도, 거부된 권한도 없습니다."><br><sub>Android의 TKey 앱 권한 화면: 허용된 권한도, 거부된 권한도 없습니다.</sub></p>

<!-- tkey-news-1.0.42 -->
## 1.0.42의 새로운 기능

Telex, VNI 또는 두 방식을 함께 쓰는 **Telex + VNI**를 선택할 수 있습니다. 키보드의 한 줄이 현재 입력 방식을 알려 줍니다. 설정에서 방식을 고르면 베트남어로 전환되며, 현재 EN/VI 모드를 유지할 수도 있습니다.

실험 기능 **자동 부호 닫기**는 iê, ươ, uô를 자동으로 닫아 줍니다(tieng1 → tiếng). 꺼져 있어도 체험 방에서 써 보고, 마음에 들면 켜세요. Telex나 VNI를 아직 모른다면 먼저 타자 학습부터 시작하세요.

## 🆕 1.0.42 새로운 기능

🎬 **체험 영상**: [TKey 1.0.42 기능 및 사용 영상 시청 (MP4, 04:43)](https://github.com/tuannvbg/TKey/releases/download/v1.0.42/G1REC_2026_1227_015903.mp4)

- **입력 방식 전환 및 상태 표시**: Telex, Simple Telex 1 & 2, VNI, Telex + VNI 빠른 선택 메뉴와 키보드 상단 상태 표시줄.
- **베트남어 입력 연습**: 19개 대화형 연습 문장, 실시간 키 안내, 시작 시 자동 키보드 활성화 및 종료 시 이전 입력 방식 복원.
- **자동 성조 시험실**: 복잡한 이중 모음(`tiếng`, `người`, `rượu`)을 성조 키 없이 간편하게 입력; Telex와 VNI 탭 즉시 전환.
- **명절 및 화려한 불꽃놀이**: 18개 명절 불꽃놀이, 황금빛 텍스트 효과 및 15개 언어 축하 인사.
- **명절별 상태 표시줄 설정**: 각 명절 및 계절별로 입력 방식 표시줄 표시 여부 개별 제어.

<p align="center"><img src="docs/images/16-festive-fireworks-2027.jpg" width="260" alt="TKey 2027 새해 불꽃놀이 효과"><br><sub>TKey 화려한 불꽃놀이와 축하 인사.</sub></p>

<table>
<tr>
  <td align="center" width="25%"><img src="docs/images/17-learn-typing.jpg" width="180" alt="입력 연습"><br><sub>입력 연습</sub></td>
  <td align="center" width="25%"><img src="docs/images/18-room-trial-telex.jpg" width="180" alt="시험실 (Telex)"><br><sub>시험실 (Telex)</sub></td>
  <td align="center" width="25%"><img src="docs/images/19-room-trial-vni.jpg" width="180" alt="시험실 (VNI)"><br><sub>시험실 (VNI)</sub></td>
  <td align="center" width="25%"><img src="docs/images/20-typing-status-vni.jpg" width="180" alt="상태 표시 및 VNI"><br><sub>상태 표시 및 VNI</sub></td>
</tr>
</table>

## 🆕 1.0.41 새 기능

- 제안 바의 빠른 계산기. 알기 쉬운 오류 메시지 제공.
- 선택한 텍스트용 대소문자 및 성조 도구.
- 앱마다 언어 설정.
- 바의 긴 글자는 옆으로 스크롤되고, 긴 구절 칸도 밀어서 볼 수 있으며, NOTE 칸이 추가되었습니다.
- '타이핑 느낌' 슬라이더와 개발자용 키 줄.
- VNI 입력 방식.

<p align="center"><img src="docs/images/15-vni-typing-style.jpg" width="260" alt="'Typing style'에서 Telex, Simple Telex와 함께 VNI를 선택합니다."><br><sub>'Typing style'에서 Telex, Simple Telex와 함께 VNI를 선택합니다.</sub></p>

## 📸 스크린샷

<table>
<tr><td align="center" width="33%"><img src="docs/images/01-telex.jpg" width="200" alt="Telex 입력"><br><sub>Telex 입력</sub></td><td align="center" width="33%"><img src="docs/images/02-strip-emoji.jpg" width="200" alt="추천 바의 이모지"><br><sub>추천 바의 이모지</sub></td><td align="center" width="33%"><img src="docs/images/03-emoji-panel.jpg" width="200" alt="이모지 패널"><br><sub>이모지 패널</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/03b-emoji-large.jpg" width="200" alt="큰 이모지"><br><sub>큰 이모지</sub></td><td align="center" width="33%"><img src="docs/images/04-my-emoji.jpg" width="200" alt="내 이모지"><br><sub>내 이모지</sub></td><td align="center" width="33%"><img src="docs/images/05-notes.jpg" width="200" alt="메모"><br><sub>메모</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/06-clipboard.jpg" width="200" alt="클립보드"><br><sub>클립보드</sub></td><td align="center" width="33%"><img src="docs/images/07-shortcuts.jpg" width="200" alt="단축 입력"><br><sub>단축 입력</sub></td><td align="center" width="33%"><img src="docs/images/08-themes.jpg" width="200" alt="테마"><br><sub>테마</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/09-apps-off.jpg" width="200" alt="TKey를 끄는 앱"><br><sub>TKey를 끄는 앱</sub></td><td align="center" width="33%"><img src="docs/images/10-phrases.jpg" width="200" alt="구절 추천"><br><sub>구절 추천</sub></td><td align="center" width="33%"><img src="docs/images/11-about-credits.jpg" width="200" alt="정보 및 크레딧"><br><sub>정보 및 크레딧</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/12-one-handed-left.jpg" width="200" alt="한 손 모드: 왼쪽"><br><sub>한 손 모드: 왼쪽</sub></td><td align="center" width="33%"><img src="docs/images/13-one-handed-right.jpg" width="200" alt="한 손 모드: 오른쪽"><br><sub>한 손 모드: 오른쪽</sub></td><td align="center" width="33%"><img src="docs/images/14-settings-keyboard.jpg" width="200" alt="키 누름 소리 · 키보드 크기 · 한 손 모드"><br><sub>키 누름 소리 · 키보드 크기 · 한 손 모드</sub></td></tr>
</table>

## 🌐 15개 표시 언어

TKey의 언어는 설정에서 고릅니다.

<table>
<tr><td align="center" width="33%"><a href="README.vi.md"><img src="docs/images/lang-vi.jpg" width="200" alt="Tiếng Việt"></a><br><sub>🇻🇳 <a href="README.vi.md">Tiếng Việt</a></sub></td><td align="center" width="33%"><a href="README.md"><img src="docs/images/lang-en.jpg" width="200" alt="English"></a><br><sub>🇬🇧 <a href="README.md">English</a></sub></td><td align="center" width="33%"><a href="README.zh.md"><img src="docs/images/lang-zh.jpg" width="200" alt="中文"></a><br><sub>🇨🇳 <a href="README.zh.md">中文</a></sub></td></tr>
<tr><td align="center" width="33%"><a href="README.ru.md"><img src="docs/images/lang-ru.jpg" width="200" alt="Русский"></a><br><sub>🇷🇺 <a href="README.ru.md">Русский</a></sub></td><td align="center" width="33%"><a href="README.fr.md"><img src="docs/images/lang-fr.jpg" width="200" alt="Français"></a><br><sub>🇫🇷 <a href="README.fr.md">Français</a></sub></td><td align="center" width="33%"><a href="README.de.md"><img src="docs/images/lang-de.jpg" width="200" alt="Deutsch"></a><br><sub>🇩🇪 <a href="README.de.md">Deutsch</a></sub></td></tr>
<tr><td align="center" width="33%"><a href="README.uk.md"><img src="docs/images/lang-uk.jpg" width="200" alt="Українська"></a><br><sub>🇺🇦 <a href="README.uk.md">Українська</a></sub></td><td align="center" width="33%"><a href="README.cs.md"><img src="docs/images/lang-cs.jpg" width="200" alt="Čeština"></a><br><sub>🇨🇿 <a href="README.cs.md">Čeština</a></sub></td><td align="center" width="33%"><a href="README.ja.md"><img src="docs/images/lang-ja.jpg" width="200" alt="日本語"></a><br><sub>🇯🇵 <a href="README.ja.md">日本語</a></sub></td></tr>
<tr><td align="center" width="33%"><a href="README.ko.md"><img src="docs/images/lang-ko.jpg" width="200" alt="한국어"></a><br><sub>🇰🇷 <a href="README.ko.md">한국어</a></sub></td><td align="center" width="33%"><a href="README.km.md"><img src="docs/images/lang-km.jpg" width="200" alt="ខ្មែរ"></a><br><sub>🇰🇭 <a href="README.km.md">ខ្មែរ</a></sub></td><td align="center" width="33%"><a href="README.lo.md"><img src="docs/images/lang-lo.jpg" width="200" alt="ລາວ"></a><br><sub>🇱🇦 <a href="README.lo.md">ລາວ</a></sub></td></tr>
<tr><td align="center" width="33%"><a href="README.hi.md"><img src="docs/images/lang-hi.jpg" width="200" alt="हिन्दी"></a><br><sub>🇮🇳 <a href="README.hi.md">हिन्दी</a></sub></td><td align="center" width="33%"><a href="README.ta.md"><img src="docs/images/lang-ta.jpg" width="200" alt="தமிழ்"></a><br><sub>🇮🇳 <a href="README.ta.md">தமிழ்</a></sub></td><td align="center" width="33%"><a href="README.be.md"><img src="docs/images/lang-be.jpg" width="200" alt="Беларуская"></a><br><sub>🇧🇾 <a href="README.be.md">Беларуская</a></sub></td></tr>
</table>

## 🔄 영어/베트남어 자동 전환

설정의 **자동 전환** 스위치는 입력 중 모든 자동 언어 전환을 제어합니다.

- **켜짐:** 영어 단어를 입력하면(예: `ww` 입력 후 스페이스) 키보드가 영어로 바뀌고, 필요할 때 다시 돌아옵니다. **5초 일시 정지**는 직접 언어를 바꾼 뒤 잠시 이 동작을 멈춥니다.
- **꺼짐:** 키보드가 스스로 언어를 **절대** 바꾸지 않습니다. 일시 정지 옵션은 더 이상 쓸모가 없어 흐리게 표시됩니다. 표준 Telex에서는 `ww`가 "w" 하나가 됩니다("ww"를 얻으려면 `www` 입력).
- **웹과 이메일은 영어**는 별도 설정입니다. 켜면 웹 주소와 이메일 입력란은 자동 전환 스위치와 관계없이 항상 영어를 사용합니다.

## 📱 플랫폼

- **Android:** 개발 중이며 실제 사용으로 테스트하고 있습니다.
- **iOS와 macOS:** 저장소의 해당 폴더는 Vikey에서 물려받은 코드이며 TKey에서 **수정하거나 테스트하지 않았습니다**. 저는 Mac이나 Linux 기기가 없어서 기회가 되면 친구의 iPhone으로 시도해 보겠습니다. 기기가 있고 도와주실 분은 언제든 환영합니다.

## 📥 다운로드 및 설치

[Releases](../../releases)의 최신 릴리스 Assets에서 APK를 내려받으세요. 설치 후 휴대폰 설정에서 TKey 키보드를 켜고 현재 키보드로 선택하세요.

## 🛡️ Play 프로텍트 경고

TKey는 아직 Google Play에 없어서 처음 설치할 때 Google Play 프로텍트가 아래 화면을 보여 줄 수 있습니다. Play 프로텍트가 아직 모르는 새 앱에는 정상적인 일입니다.

1. **앱 검사**(스크린샷에서는 "App scan recommended"): Play 프로텍트가 APK를 Google에 보내 보안 검사를 받자고 제안합니다. **앱 검사**를 탭하세요.
2. **이 앱은 안전해 보입니다**(스크린샷에서는 "This app looks safe"): 검사 후 **설치**를 탭하세요.

<p>
<img src="docs/images/play-protect-scan.jpg" width="260" alt="Play 프로텍트가 TKey 검사를 제안">
<img src="docs/images/play-protect-safe.jpg" width="260" alt="Play 프로텍트: 이 앱은 안전해 보입니다">
</p>

직접 확인할 수도 있습니다. 소스 코드는 이 저장소에 공개되어 있고, Releases의 APK는 이를 바탕으로 GitHub Actions가 빌드하며, 아래 SHA-256의 키로 서명됩니다.

## 🐞 의견과 버그 신고

GitHub에서 [Issues](../../issues/new)를 열어 주세요(GitHub 계정 필요). 버전(TKey 설정 화면 맨 아래에 표시)과 재현 방법을 적어 주세요.

## 🙏 크레딧과 라이선스

- Vikey: Tony Dinh이 설계하고 개발.
- OpenKey: Tuyen Mai.
- TKey: Tuấn Nguyễn(@tuannvbg)의 독립 분기. Android 개발, 새 기능은 Perplexity AI와 함께 vibe-coding으로 제작.
- 소스 코드는 **GPL-3.0** 라이선스이며 TKey도 GPL-3.0으로 공개됩니다. `LICENSE` 파일을 참고하세요.
- 힌디어, 타밀어, 벨라루스어는 Perplexity AI의 창업자(Aravind Srinivas, Denis Yarats, Johnny Ho, Andy Konwinski)에게 감사하는 마음으로 추가했습니다. 이들의 뿌리에는 인도와 벨라루스가 포함됩니다.

## 🔐 공식 서명

GitHub Releases에 게시된 모든 TKey APK는 같은 키로 서명됩니다.

SHA-256: `60:EF:A6:9B:33:24:9F:DD:69:11:46:2B:F9:50:E9:AD:5B:92:EE:46:5E:91:65:A6:0B:6F:58:33:92:78:7E:A2`
