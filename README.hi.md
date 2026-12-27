# TKey

[🇻🇳 Tiếng Việt](README.vi.md) · [🇬🇧 English](README.md) · [🇨🇳 中文](README.zh.md) · [🇷🇺 Русский](README.ru.md) · [🇫🇷 Français](README.fr.md) · [🇩🇪 Deutsch](README.de.md) · [🇺🇦 Українська](README.uk.md) · [🇨🇿 Čeština](README.cs.md) · [🇯🇵 日本語](README.ja.md) · [🇰🇷 한국어](README.ko.md) · [🇰🇭 ខ្មែរ](README.km.md) · [🇱🇦 ລາວ](README.lo.md) · 🇮🇳 **हिन्दी** · [🇮🇳 தமிழ்](README.ta.md) · [🇧🇾 Беларуская](README.be.md)

> 🪟 Windows पर झंडे अक्षरों (VN, GB) के रूप में दिख सकते हैं। [Flag Emoji for Windows Pro](https://github.com/tuannvbg/flag-emoji-for-windows-pro) से इसे ठीक करें।

**TKey** Android के लिए वियतनामी कीबोर्ड है, जो Tony Dinh के [Vikey](https://vikey.app) (जो स्वयं Tuyen Mai के OpenKey पर आधारित है) पर आधारित Tuấn Nguyễn ([@tuannvbg](https://github.com/tuannvbg)) की स्वतंत्र शाखा है।

नींव Vikey और OpenKey टीम से आती है: टाइपिंग इंजन, शब्द सुझाव, भाषा मॉडल, इमोजी कीबोर्ड, फ़ील्ड के अनुसार लेआउट और VI/EN कोना। दिसंबर 2026 में इस टीम ने iOS संस्करण से तालमेल पूरा किया: सुझाव मॉडल, कीबोर्ड की ज्यामिति और रंग, इमोजी ग्रिड और वियतनामी वर्तनी जाँच।

TKey 20 दिसंबर 2026 से शुरू होता है। पहले व्यवहार सुधार ने स्विच बंद होने पर अंग्रेज़ी में जाने से रोका; उसके बाद नोट्स, शॉर्टकट, शब्द सीखना, रंग थीम, Telex के साथ VNI, टाइपिंग पाठ, त्योहार प्रभाव और 15 भाषाओं का इंटरफ़ेस जुड़ा, जबकि Vikey का तेज़ और हल्का इंजन बना रहा।

<p align="center"><img src="docs/images/02-strip-emoji.jpg" width="300" alt="TKey"></p>

<p align="center">
  <img src="readme_images/style-1-en-telex.jpg" width="180" alt="English Telex">
  <img src="readme_images/style-2-menu.jpg" width="180" alt="Menu">
  <img src="readme_images/style-3-vni-switches-to-vi.jpg" width="180" alt="VNI switches to Vietnamese">
  <img src="readme_images/style-4-typing-vietnamese.jpg" width="180" alt="Typing Vietnamese">
</p>


✨ TKey क्या जोड़ता है

- Telex, VNI और Telex + VNI, साथ में वैकल्पिक स्वतः स्वर चिह्न
- शब्द, वाक्यांश और मुहावरे सुझाव; आपके लिखे शब्द सीखता है
- 10 रंग थीम, अंक पंक्ति, एक हाथ मोड, 5 कीबोर्ड आकार
- नोट्स, क्लिपबोर्ड इतिहास और {date} {time} {clip} वाले शॉर्टकट
- इमोजी कीबोर्ड, टाइपिंग प्रभाव और चंद्र कैलेंडर के त्योहार प्रभाव
- वियतनामी टाइपिंग पाठ और 15 भाषाओं का इंटरफ़ेस

## 🤝 TKey और Vikey

- **Vikey** को Tony Dinh ने डिज़ाइन और विकसित किया है, जो Tuyen Mai के ओपन-सोर्स प्रोजेक्ट **OpenKey** पर आधारित है।
- **TKey** Tuấn Nguyễn की स्वतंत्र शाखा है जो Vikey पर बनी है: Android का विकास Tuấn Nguyễn करते हैं, और नई सुविधाएँ Perplexity AI के साथ vibe-coding से बनाई गई हैं।
- TKey का Vikey के लेखकों से कोई संबंध नहीं है और यह Vikey की जगह नहीं लेता। दोनों ऐप साथ-साथ इंस्टॉल हो सकते हैं (TKey की अपनी ऐप आईडी `io.github.tuannvbg.tkey` है)।
- यदि आपको मूल ऐप चाहिए, तो [vikey.app](https://vikey.app) पर Vikey का उपयोग करें।

<!-- who-did-what -->

### किसने क्या बनाया

आप इसे git इतिहास में खुद जाँच सकते हैं: TKey शुरू होने से पहले Vikey का आख़िरी commit `ccfce22` है; उसके बाद का सब कुछ TKey का है।

**Vikey से विरासत में मिला**

- Telex और Simple Telex वाला टाइपिंग इंजन
- अंग्रेज़ी/वियतनामी का स्वतः बदलाव और “वेब व ईमेल के लिए अंग्रेज़ी”
- वर्तनी जाँच, अमान्य शब्द पर कुंजी लौटाना, नई स्वर-चिह्न स्थिति (hoà/hòa)
- शब्द सुझाव, स्वतः सुधार, स्वतः बड़े अक्षर
- टाइप करते समय कंपन और दो बार स्पेस दबाने पर पूर्ण विराम
- teencode, कोड और स्लैंग का संचालन; दो भाषाओं में खोज वाला इमोजी पैनल

**TKey ने जोड़ा**

- नोट्स, क्लिपबोर्ड इतिहास और टेक्स्ट शॉर्टकट
- सुझाव पट्टी पर इमोजी, वाक्यांश सुझाव, सीखे हुए शब्द, कैलकुलेटर, बड़े/छोटे अक्षर और स्वर-चिह्न टूल
- VNI और मिश्रित टाइपिंग शैली, टाइपिंग पाठ, अभ्यास कक्ष, स्वतः सर्कमफ्लेक्स (प्रायोगिक)
- थीम, नंबर पंक्ति, डेवलपर कुंजी पंक्ति, कुंजी आकार, एक हाथ मोड
- स्पेस बार के पास की कुंजी (Vikey में केवल “कीबोर्ड बदलें” था; TKey पूर्ण विराम, TKey सेटिंग और नोट्स जोड़ता है), कुंजी ध्वनि और टाइपिंग का एहसास
- टाइपिंग प्रभाव, मौसमी प्रभाव, त्योहार और आतिशबाज़ी
- ऐसे ऐप जहाँ TKey बंद रहता है, हर ऐप की अलग भाषा, JSON निर्यात और आयात
- 15 इंटरफ़ेस भाषाएँ, इंटरनेट अनुमति नहीं

## 💡 TKey क्यों

मैं रोज़ Vikey इस्तेमाल करता हूँ और कीबोर्ड पर ही कुछ और चीज़ें चाहता था: त्वरित नोट्स, अभी कॉपी किया हुआ दोबारा देखना, बार-बार उपयोग होने वाले वाक्यांशों के लिए टेक्स्ट शॉर्टकट, और इमोजी सुझाव। TKey ठीक इन्हीं ज़रूरतों के लिए बना है।

## 🤖 vibe-coding से बना

TKey vibe-coding से बना है: एक पूर्व पेशेवर प्रोग्रामर, जो Kotlin में नया है, ने विचार और तर्क बताए, असली डिवाइस पर परीक्षण और डीबग किया, जबकि [Perplexity AI](https://www.perplexity.ai) ने Tony Dinh के Vikey के ऊपर कोड लिखा। मैं सभी को vibe-coding आज़माने के लिए प्रोत्साहित करता हूँ, क्योंकि यह दिखाता है कि AI कितना बेहतर हो रहा है, लेकिन बनाने वाले को फिर भी परीक्षण करना और नतीजे की ज़िम्मेदारी लेनी होती है।

<!-- tested-on-real-phone -->

TKey की हर सुविधा रिलीज़ से पहले Tuấn Nguyễn असली फ़ोन पर परखते हैं और खुद डिबग करते हैं; Perplexity AI कोड और दस्तावेज़ लिखने में मदद करता है।

## ✨ जोड़ी गई सुविधाएँ

| सुविधा | विवरण |
|---|---|
| 😀 इमोजी | शब्द टाइप करते समय सुझाव पट्टी में इमोजी ("mưa" से 🌧, "xe hơi" से 🚗), खोज और श्रेणियों वाला पूरा इमोजी पैनल, और अपने शब्द-इमोजी जोड़े बनाने के लिए "मेरे इमोजी"। Vikey का मूल ग्रिड या बड़े इमोजी चुनें। |
| 💬 वाक्यांश सुझाव | शब्द के तुरंत बाद पट्टी उसे उस शब्द के साथ सुझाती है जो अक्सर आगे आता है ("bão" से "bão táp"); दोनों जोड़ने के लिए टैप करें। TKey आपके सबसे ज़्यादा इस्तेमाल होने वाले शब्द केवल आपके फ़ोन पर सीखता है और पासवर्ड, वेब व ईमेल फ़ील्ड छोड़ देता है। आप अपने मुहावरे और वाक्यांश जोड़ सकते हैं। |
| 📝 नोट्स | सहेजें, पिन करें, खोजें, क्रमबद्ध करें, लगातार कई नोट्स लिखें, बिना सहेजे निकलने पर चेतावनी। |
| 📋 क्लिपबोर्ड इतिहास | आपकी कॉपी की हुई चीज़ों का इतिहास, ताकि उन्हें दोबारा पेस्ट कर सकें; संवेदनशील सामग्री (पासवर्ड) छोड़ दी जाती है। |
| ⚡ शॉर्टकट | संक्षिप्त रूप टाइप करके स्पेस दबाएँ तो वह पूरे वाक्यांश से बदल जाता है (जैसे `vn` से "Việt Nam"); पिन, खोज, क्रम और पुष्टि के साथ हटाने की सुविधा। |
| 🎨 थीम और संख्या पंक्ति | दस रंगीन थीम और स्वचालित (हल्के या गहरे मोड के अनुसार), अक्षरों के ऊपर वैकल्पिक संख्या पंक्ति, और पट्टी पर वैकल्पिक गियर जो एक टैप में TKey की सेटिंग्स खोलता है। |
| 🚫 वे ऐप जहाँ TKey बंद है | आपके चुने ऐप में कीबोर्ड ठीक वही टाइप करता है जो आप दबाते हैं: न Telex, न सुझाव, न ऑटो-करेक्ट। Termux या गेम के लिए अच्छा। |
| 💾 एक्सपोर्ट और इम्पोर्ट | नोट्स, शॉर्टकट, सीखे शब्द, अपने इमोजी और मुहावरों का JSON फ़ाइल में बैकअप लें; इम्पोर्ट मिलाता है और डुप्लिकेट छोड़ देता है। |
| 🌐 15 इंटरफ़ेस भाषाएँ | सेटिंग्स, कीबोर्ड पैनल और बिल्ड नोट्स उसी भाषा में दिखते हैं जो आप TKey के लिए चुनते हैं। |
| 🔒 इंटरनेट अनुमति नहीं | TKey Android से इंटरनेट की अनुमति नहीं माँगता, इसलिए आप जो टाइप करते हैं वह आपके डिवाइस से बाहर नहीं जा सकता। नोट्स, शॉर्टकट और सीखे हुए शब्द केवल फ़ोन में रहते हैं। आप Android सेटिंग › ऐप › TKey › अनुमतियाँ में जाँच सकते हैं। |

<p align="center"><img src="docs/images/no-permissions.jpg" width="260" alt="Android में TKey की ऐप अनुमतियाँ स्क्रीन: न कोई अनुमति दी गई है, न कोई अस्वीकार की गई है।"><br><sub>Android में TKey की ऐप अनुमतियाँ स्क्रीन: न कोई अनुमति दी गई है, न कोई अस्वीकार की गई है।</sub></p>

<!-- tkey-news-1.0.42 -->
## संस्करण 1.0.42 में नया

Telex, VNI या मिश्रित **Telex + VNI** (दोनों एक साथ) चुनें। कीबोर्ड पर एक पंक्ति बताती है कि कौन-सी विधि चालू है। सेटिंग में विधि चुनने पर वियतनामी मोड चालू होता है, या आप मौजूदा EN/VI मोड रख सकते हैं।

प्रयोगात्मक विकल्प **स्वतः चिह्न बंद** iê, ươ, uô को अपने-आप बंद करता है (tieng1 से tiếng)। बंद होने पर भी इसे आज़माने वाले कमरे में परखें, पसंद आए तभी चालू करें। अगर आपको Telex या VNI अभी नहीं आता, तो पहले टाइपिंग पाठ से शुरू करें।

## 🆕 1.0.42 में नया क्या है

🎬 **वीडियो वॉकथ्रू**: [TKey 1.0.42 का पूरा वीडियो वॉकथ्रू देखें (MP4, 04:43)](https://github.com/tuannvbg/TKey/releases/download/v1.0.42/G1REC_2026_1227_015903.mp4)

- **टाइपिंग शैली स्विचर और अनुकूली स्थिति**: Telex, Simple Telex 1 और 2, VNI, और Telex + VNI के लिए त्वरित मेनू; कीबोर्ड के ऊपर अनुकूली स्थिति रेखा।
- **वियतनामी टाइपिंग सीखें**: कुंजी गाइड के साथ 19 अभ्यास लाइनें, प्रवेश पर स्वतः कीबोर्ड फोकस, और बाहर निकलने पर पुरानी टाइपिंग शैली की पुनर्स्थापना।
- **ऑटो-क्लोज़ मार्क्स ट्रायल रूम**: बिना अतिरिक्त कुंजी दबाए जटिल स्वरों (`tiếng`, `người`, `rượu`) का अभ्यास करें; Telex और VNI के बीच त्वरित स्विचिंग।
- **त्योहार और भव्य आतिशबाजी**: 18 त्योहार शानदार आतिशबाजी, सुनहरे चमकते पाठ और 15 भाषाओं में शुभकामनाओं के साथ।
- **प्रति-त्योहार स्थिति रेखा नियंत्रण**: प्रत्येक त्योहार और मौसम के लिए टाइपिंग शैली रेखा को स्वतंत्र रूप से चालू या बंद करें।

<p align="center"><img src="docs/images/16-festive-fireworks-2027.jpg" width="260" alt="TKey में नया साल 2027 भव्य आतिशबाजी प्रभाव"><br><sub>TKey पर भव्य आतिशबाजी और उत्सव की शुभकामनाएं।</sub></p>

<table>
<tr>
  <td align="center" width="25%"><img src="docs/images/17-learn-typing.jpg" width="180" alt="टाइपिंग सीखें"><br><sub>टाइपिंग सीखें</sub></td>
  <td align="center" width="25%"><img src="docs/images/18-room-trial-telex.jpg" width="180" alt="ट्रायल रूम (Telex)"><br><sub>ट्रायल रूम (Telex)</sub></td>
  <td align="center" width="25%"><img src="docs/images/19-room-trial-vni.jpg" width="180" alt="ट्रायल रूम (VNI)"><br><sub>ट्रायल रूम (VNI)</sub></td>
  <td align="center" width="25%"><img src="docs/images/20-typing-status-vni.jpg" width="180" alt="स्थिति रेखा और VNI"><br><sub>स्थिति रेखा और VNI</sub></td>
</tr>
</table>

## 🆕 1.0.41 में नया

- सुझाव पट्टी पर त्वरित कैलकुलेटर, आसान त्रुटि संदेशों के साथ।
- चयनित पाठ के लिए बड़े/छोटे अक्षर और उच्चारण-चिह्न के टूल।
- हर ऐप के लिए अलग भाषा।
- पट्टी का लंबा पाठ बग़ल में स्क्रॉल होता है, लंबे वाक्यांश वाले खाने खिसकते हैं, और NOTE खाना जुड़ा।
- «टाइपिंग का एहसास» स्लाइडर और डेवलपर कुंजी पंक्ति।
- VNI टाइपिंग शैली।

<p align="center"><img src="docs/images/15-vni-typing-style.jpg" width="260" alt="«Typing style» में Telex और Simple Telex के साथ VNI चुनें।"><br><sub>«Typing style» में Telex और Simple Telex के साथ VNI चुनें।</sub></p>

## 📸 स्क्रीनशॉट

<table>
<tr><td align="center" width="33%"><img src="docs/images/01-telex.jpg" width="200" alt="Telex टाइपिंग"><br><sub>Telex टाइपिंग</sub></td><td align="center" width="33%"><img src="docs/images/02-strip-emoji.jpg" width="200" alt="पट्टी में इमोजी"><br><sub>पट्टी में इमोजी</sub></td><td align="center" width="33%"><img src="docs/images/03-emoji-panel.jpg" width="200" alt="इमोजी पैनल"><br><sub>इमोजी पैनल</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/03b-emoji-large.jpg" width="200" alt="बड़े इमोजी"><br><sub>बड़े इमोजी</sub></td><td align="center" width="33%"><img src="docs/images/04-my-emoji.jpg" width="200" alt="मेरे इमोजी"><br><sub>मेरे इमोजी</sub></td><td align="center" width="33%"><img src="docs/images/05-notes.jpg" width="200" alt="नोट्स"><br><sub>नोट्स</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/06-clipboard.jpg" width="200" alt="क्लिपबोर्ड"><br><sub>क्लिपबोर्ड</sub></td><td align="center" width="33%"><img src="docs/images/07-shortcuts.jpg" width="200" alt="शॉर्टकट"><br><sub>शॉर्टकट</sub></td><td align="center" width="33%"><img src="docs/images/08-themes.jpg" width="200" alt="थीम"><br><sub>थीम</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/09-apps-off.jpg" width="200" alt="वे ऐप जहाँ TKey बंद है"><br><sub>वे ऐप जहाँ TKey बंद है</sub></td><td align="center" width="33%"><img src="docs/images/10-phrases.jpg" width="200" alt="वाक्यांश सुझाव"><br><sub>वाक्यांश सुझाव</sub></td><td align="center" width="33%"><img src="docs/images/11-about-credits.jpg" width="200" alt="परिचय और आभार"><br><sub>परिचय और आभार</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/12-one-handed-left.jpg" width="200" alt="एक हाथ मोड: बाएँ"><br><sub>एक हाथ मोड: बाएँ</sub></td><td align="center" width="33%"><img src="docs/images/13-one-handed-right.jpg" width="200" alt="एक हाथ मोड: दाएँ"><br><sub>एक हाथ मोड: दाएँ</sub></td><td align="center" width="33%"><img src="docs/images/14-settings-keyboard.jpg" width="200" alt="कुंजी की आवाज़ · कीबोर्ड का आकार · एक हाथ मोड"><br><sub>कुंजी की आवाज़ · कीबोर्ड का आकार · एक हाथ मोड</sub></td></tr>
</table>

## 🌐 15 इंटरफ़ेस भाषाएँ

TKey की भाषा उसकी सेटिंग्स में चुनें। उस भाषा को देखने के लिए स्क्रीनशॉट पर टैप करें।

<table>
<tr><td align="center" width="33%"><a href="README.vi.md"><img src="docs/images/lang-vi.jpg" width="200" alt="Tiếng Việt"></a><br><sub>🇻🇳 <a href="README.vi.md">Tiếng Việt</a></sub></td><td align="center" width="33%"><a href="README.md"><img src="docs/images/lang-en.jpg" width="200" alt="English"></a><br><sub>🇬🇧 <a href="README.md">English</a></sub></td><td align="center" width="33%"><a href="README.zh.md"><img src="docs/images/lang-zh.jpg" width="200" alt="中文"></a><br><sub>🇨🇳 <a href="README.zh.md">中文</a></sub></td></tr>
<tr><td align="center" width="33%"><a href="README.ru.md"><img src="docs/images/lang-ru.jpg" width="200" alt="Русский"></a><br><sub>🇷🇺 <a href="README.ru.md">Русский</a></sub></td><td align="center" width="33%"><a href="README.fr.md"><img src="docs/images/lang-fr.jpg" width="200" alt="Français"></a><br><sub>🇫🇷 <a href="README.fr.md">Français</a></sub></td><td align="center" width="33%"><a href="README.de.md"><img src="docs/images/lang-de.jpg" width="200" alt="Deutsch"></a><br><sub>🇩🇪 <a href="README.de.md">Deutsch</a></sub></td></tr>
<tr><td align="center" width="33%"><a href="README.uk.md"><img src="docs/images/lang-uk.jpg" width="200" alt="Українська"></a><br><sub>🇺🇦 <a href="README.uk.md">Українська</a></sub></td><td align="center" width="33%"><a href="README.cs.md"><img src="docs/images/lang-cs.jpg" width="200" alt="Čeština"></a><br><sub>🇨🇿 <a href="README.cs.md">Čeština</a></sub></td><td align="center" width="33%"><a href="README.ja.md"><img src="docs/images/lang-ja.jpg" width="200" alt="日本語"></a><br><sub>🇯🇵 <a href="README.ja.md">日本語</a></sub></td></tr>
<tr><td align="center" width="33%"><a href="README.ko.md"><img src="docs/images/lang-ko.jpg" width="200" alt="한국어"></a><br><sub>🇰🇷 <a href="README.ko.md">한국어</a></sub></td><td align="center" width="33%"><a href="README.km.md"><img src="docs/images/lang-km.jpg" width="200" alt="ខ្មែរ"></a><br><sub>🇰🇭 <a href="README.km.md">ខ្មែរ</a></sub></td><td align="center" width="33%"><a href="README.lo.md"><img src="docs/images/lang-lo.jpg" width="200" alt="ລາວ"></a><br><sub>🇱🇦 <a href="README.lo.md">ລາວ</a></sub></td></tr>
<tr><td align="center" width="33%"><a href="README.hi.md"><img src="docs/images/lang-hi.jpg" width="200" alt="हिन्दी"></a><br><sub>🇮🇳 <a href="README.hi.md">हिन्दी</a></sub></td><td align="center" width="33%"><a href="README.ta.md"><img src="docs/images/lang-ta.jpg" width="200" alt="தமிழ்"></a><br><sub>🇮🇳 <a href="README.ta.md">தமிழ்</a></sub></td><td align="center" width="33%"><a href="README.be.md"><img src="docs/images/lang-be.jpg" width="200" alt="Беларуская"></a><br><sub>🇧🇾 <a href="README.be.md">Беларуская</a></sub></td></tr>
</table>

## 🔄 अंग्रेज़ी/वियतनामी ऑटो-स्विच

सेटिंग्स में **ऑटो-स्विच** टाइप करते समय भाषा के सभी स्वचालित बदलाव नियंत्रित करता है:

- **चालू:** जब आप अंग्रेज़ी शब्द टाइप करते हैं (जैसे `ww` और फिर स्पेस), तो कीबोर्ड अंग्रेज़ी पर चला जाता है और ज़रूरत पड़ने पर लौट आता है। **5 सेकंड का विराम** आपके हाथ से भाषा बदलने के बाद इसे कुछ देर रोक देता है।
- **बंद:** कीबोर्ड खुद से **कभी** भाषा नहीं बदलता। विराम का विकल्प धुंधला हो जाता है क्योंकि वह अब कुछ नहीं करता। मानक Telex में `ww` से केवल एक "w" बनता है ("ww" के लिए `www` टाइप करें)।
- **वेब और ईमेल के लिए अंग्रेज़ी** अलग सेटिंग है: चालू होने पर वेब पता और ईमेल फ़ील्ड हमेशा अंग्रेज़ी का उपयोग करते हैं, चाहे ऑटो-स्विच कुछ भी हो।

## 📱 प्लेटफ़ॉर्म

- **Android:** विकास जारी है और असली उपयोग में परखा जा रहा है।
- **iOS और macOS:** रिपॉज़िटरी के संबंधित फ़ोल्डर Vikey से विरासत में मिला कोड हैं और **TKey ने उन्हें न बदला है, न परखा है**। मेरे पास Mac या Linux नहीं है, इसलिए मौका मिलने पर दोस्तों के iPhone पर आज़माऊँगा। जिनके पास डिवाइस है और जो मदद करना चाहते हैं, उनका स्वागत है।

## 📥 डाउनलोड और इंस्टॉल

[Releases](../../releases) पर नवीनतम रिलीज़ के Assets से APK डाउनलोड करें। इंस्टॉल के बाद फ़ोन की सेटिंग्स खोलें, TKey कीबोर्ड चालू करें और उसे सक्रिय कीबोर्ड चुनें।

## 🛡️ Play Protect की चेतावनियाँ

TKey अभी Google Play पर नहीं है, इसलिए पहली बार इंस्टॉल करते समय Google Play Protect नीचे की स्क्रीन दिखा सकता है। जिस नए ऐप को Play Protect ने पहले नहीं देखा, उसके लिए यह सामान्य है:

1. **ऐप स्कैन करें** (स्क्रीनशॉट में "App scan recommended"): Play Protect APK को सुरक्षा जाँच के लिए Google को भेजने का सुझाव देता है। **ऐप स्कैन करें** पर टैप करें।
2. **यह ऐप सुरक्षित लगता है** (स्क्रीनशॉट में "This app looks safe"): स्कैन के बाद **इंस्टॉल करें** पर टैप करें।

<p>
<img src="docs/images/play-protect-scan.jpg" width="260" alt="Play Protect TKey को स्कैन करने के लिए कहता है">
<img src="docs/images/play-protect-safe.jpg" width="260" alt="Play Protect: यह ऐप सुरक्षित लगता है">
</p>

आप खुद भी जाँच सकते हैं: सोर्स कोड इसी रिपॉज़िटरी में सार्वजनिक है, Releases के APK इसी से GitHub Actions द्वारा बनाए जाते हैं, और हर एक उस कुंजी से हस्ताक्षरित है जिसका SHA-256 नीचे दिया गया है।

## 🐞 प्रतिक्रिया और बग रिपोर्ट

GitHub पर [Issues](../../issues/new) खोलें (GitHub खाता चाहिए)। कृपया संस्करण (TKey सेटिंग्स स्क्रीन के नीचे दिखता है) और समस्या दोहराने के चरण लिखें।

## 🙏 आभार और लाइसेंस

- Vikey, Tony Dinh द्वारा डिज़ाइन और विकसित।
- OpenKey, Tuyen Mai द्वारा।
- TKey, Tuấn Nguyễn (@tuannvbg) की स्वतंत्र शाखा: Android विकास, नई सुविधाएँ Perplexity AI के साथ vibe-coding से बनाई गईं।
- सोर्स कोड **GPL-3.0** लाइसेंस के अंतर्गत है; TKey भी GPL-3.0 के तहत जारी है। `LICENSE` फ़ाइल देखें।
- हिन्दी, तमिल और बेलारूसी Perplexity AI के संस्थापकों (Aravind Srinivas, Denis Yarats, Johnny Ho और Andy Konwinski) के प्रति आभार में जोड़ी गईं, जिनकी जड़ें भारत और बेलारूस से जुड़ी हैं।

## 🔐 आधिकारिक हस्ताक्षर

GitHub Releases पर प्रकाशित सभी TKey APK एक ही कुंजी से हस्ताक्षरित हैं।

SHA-256: `60:EF:A6:9B:33:24:9F:DD:69:11:46:2B:F9:50:E9:AD:5B:92:EE:46:5E:91:65:A6:0B:6F:58:33:92:78:7E:A2`
