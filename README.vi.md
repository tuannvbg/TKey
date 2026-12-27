# TKey

🇻🇳 **Tiếng Việt** · [🇬🇧 English](README.md) · [🇨🇳 中文](README.zh.md) · [🇷🇺 Русский](README.ru.md) · [🇫🇷 Français](README.fr.md) · [🇩🇪 Deutsch](README.de.md) · [🇺🇦 Українська](README.uk.md) · [🇨🇿 Čeština](README.cs.md) · [🇯🇵 日本語](README.ja.md) · [🇰🇷 한국어](README.ko.md) · [🇰🇭 ខ្មែរ](README.km.md) · [🇱🇦 ລາວ](README.lo.md) · [🇮🇳 हिन्दी](README.hi.md) · [🇮🇳 தமிழ்](README.ta.md) · [🇧🇾 Беларуская](README.be.md)

> 🪟 Trên Windows, cờ có thể hiện thành chữ cái (VN, GB). Sửa bằng [Flag Emoji for Windows Pro](https://github.com/tuannvbg/flag-emoji-for-windows-pro).

**TKey** là bàn phím tiếng Việt cho Android, một nhánh độc lập của Tuấn Nguyễn ([@tuannvbg](https://github.com/tuannvbg)) dựa trên [Vikey](https://vikey.app) của Tony Dinh, mà Vikey lại dựa trên OpenKey của Tuyen Mai.

Nền tảng do nhóm Vikey và OpenKey xây dựng: bộ máy gõ, gợi ý từ, mô hình ngôn ngữ, bàn phím emoji, bố cục theo ô nhập và góc VI/EN. Tháng 12/2026, nhóm hoàn tất đợt đồng bộ với bản iOS, mang về mô hình gợi ý, hình học và màu bàn phím, lưới emoji và kiểm tra chính tả tiếng Việt.

TKey bắt đầu từ ngày 20/12/2026. Bản vá hành vi đầu tiên chặn việc tự chuyển sang tiếng Việt khi công tắc đang tắt; từ đó TKey thêm ghi chú, gõ tắt, học từ, giao diện màu, VNI bên cạnh Telex, phòng học gõ, hiệu ứng lễ hội và giao diện 15 ngôn ngữ, vẫn giữ bộ máy gõ nhanh và nhẹ của Vikey.

<p align="center"><img src="docs/images/02-strip-emoji.jpg" width="300" alt="TKey"></p>

<p align="center">
  <img src="readme_images/style-1-en-telex.jpg" width="180" alt="English Telex">
  <img src="readme_images/style-2-menu.jpg" width="180" alt="Menu">
  <img src="readme_images/style-3-vni-switches-to-vi.jpg" width="180" alt="VNI switches to Vietnamese">
  <img src="readme_images/style-4-typing-vietnamese.jpg" width="180" alt="Typing Vietnamese">
</p>


✨ TKey có gì thêm

- Telex, VNI và Telex + VNI, tự đóng dấu tùy chọn
- Gợi ý từ, cụm từ và thành ngữ; học từ bạn gõ
- 10 giao diện màu, hàng số, chế độ một tay, 5 cỡ bàn phím
- Ghi chú, lịch sử bảng nhớ tạm và gõ tắt có {date} {time} {clip}
- Bàn phím emoji, hiệu ứng gõ phím và hiệu ứng lễ hội theo lịch âm
- Phòng học gõ tiếng Việt và giao diện 15 ngôn ngữ

## 🤝 TKey và Vikey

- **Vikey** do Tony Dinh thiết kế và phát triển, dựa trên dự án mã nguồn mở **OpenKey** của Tuyen Mai.
- **TKey** là nhánh độc lập của Tuấn Nguyễn xây trên nền Vikey: phần Android do Tuấn Nguyễn phát triển, các tính năng mới được vibe-coding cùng Perplexity AI.
- TKey không liên kết với tác giả Vikey và không thay thế Vikey. Hai ứng dụng cài được song song (TKey dùng mã ứng dụng riêng `io.github.tuannvbg.tkey`).
- Nếu bạn muốn dùng ứng dụng gốc, hãy dùng Vikey tại [vikey.app](https://vikey.app).

<!-- who-did-what -->

### Ai làm gì

Có thể tự kiểm chứng trong lịch sử git: commit cuối của Vikey trước khi TKey bắt đầu là `ccfce22`; mọi thứ sau đó là của TKey.

**Kế thừa từ Vikey**

- Bộ máy gõ với Telex và Simple Telex
- Tự chuyển Anh/Việt và “Tiếng Anh cho web, email”
- Kiểm tra chính tả, trả lại phím khi từ sai, đặt dấu kiểu mới (hoà/hòa)
- Gợi ý từ, tự sửa lỗi gõ, tự viết hoa
- Rung khi gõ và nhấn đúp dấu cách ra dấu chấm
- Xử lý teencode, mã lập trình, từ lóng; bảng emoji tìm kiếm song ngữ

**TKey tự phát triển**

- Ghi chú, bảng nhớ tạm, gõ tắt
- Emoji trên dải gợi ý, gợi ý cụm từ, từ đã học, máy tính nhẩm, công cụ đổi hoa/thường và bỏ dấu
- Kiểu gõ VNI và hỗn hợp, Học gõ, Phòng gõ thử, Tự đóng mũ (thử nghiệm)
- Giao diện màu, hàng số, hàng phím lập trình viên, cỡ bàn phím, chế độ một tay
- Phím cạnh dấu cách (Vikey chỉ có nút chuyển bàn phím; TKey thêm dấu chấm, cài đặt TKey, ghi chú), âm thanh phím và cảm giác gõ
- Hiệu ứng gõ phím, hiệu ứng mùa, lễ hội và pháo hoa
- Ứng dụng tắt TKey, ngôn ngữ theo từng ứng dụng, xuất và nhập JSON
- 15 ngôn ngữ giao diện, không có quyền Internet

## 💡 Vì sao có TKey

Mình dùng Vikey hằng ngày và muốn có thêm vài thứ ngay trên bàn phím: lưu ghi chú nhanh, xem lại những gì vừa sao chép, gõ tắt các cụm hay dùng và gợi ý emoji. TKey được làm để giải quyết đúng những nhu cầu đó.

## 🤖 Làm bằng vibe-coding

TKey được làm bằng vibe-coding: một người từng làm lập trình viên nhưng chưa quen Kotlin mô tả ý tưởng và logic, thử trên máy thật, tự gỡ lỗi, còn [Perplexity AI](https://www.perplexity.ai) viết code, trên nền Vikey của Tony Dinh. Mình khuyến khích mọi người thử vibe-coding, vì nó cho thấy AI ngày càng hoàn thiện, nhưng người làm vẫn cần thử và chịu trách nhiệm về kết quả.

<!-- tested-on-real-phone -->

Mọi tính năng của TKey đều được Tuấn Nguyễn thử trên máy thật và tự gỡ lỗi trước khi phát hành; Perplexity AI hỗ trợ viết mã và tài liệu.

## ✨ Tính năng thêm vào

| Tính năng | Mô tả |
|---|---|
| 😀 Emoji | Gợi ý emoji ngay trên dải gợi ý khi gõ từ ("mưa" ra 🌧, "xe hơi" ra 🚗), bảng emoji đầy đủ có tìm kiếm và nhóm, và "Emoji của tôi" để tự ghép từ với emoji. Chọn lưới gốc của Vikey hoặc emoji cỡ lớn. |
| 💬 Gợi ý cụm từ | Ngay sau một từ, dải gợi ý đưa kèm từ hay đi theo ("bão" ra "bão táp"); chạm để thêm cả hai. TKey học những từ bạn hay gõ, chỉ trên máy bạn, và bỏ qua ô mật khẩu, web, email. Bạn có thể tự thêm thành ngữ và cụm từ. |
| 📝 Ghi chú | Lưu, ghim, tìm kiếm, sắp xếp, nhập nhiều ghi chú liên tiếp, cảnh báo khi thoát chưa lưu. |
| 📋 Bảng nhớ tạm | Lịch sử những gì đã sao chép để chèn lại; nội dung nhạy cảm (mật khẩu) được bỏ qua. |
| ⚡ Gõ tắt | Gõ viết tắt rồi bấm cách để thay bằng cụm đầy đủ (ví dụ `vn` thành "Việt Nam"); có ghim, tìm kiếm, sắp xếp, xóa có xác nhận. |
| 🎨 Giao diện và hàng số | Mười giao diện màu và chế độ Tự động (theo sáng/tối), hàng số tùy chọn phía trên hàng chữ, và nút bánh răng tùy chọn trên dải gợi ý để mở cài đặt TKey bằng một chạm. |
| 🚫 Ứng dụng tắt TKey | Ở những ứng dụng bạn chọn, bàn phím gõ đúng phím bạn bấm: không Telex, không gợi ý, không tự sửa. Hợp với Termux hay game. |
| 💾 Xuất và nhập | Sao lưu ghi chú, gõ tắt, từ đã học, emoji và thành ngữ của bạn ra file JSON; nhập sẽ gộp và bỏ mục trùng. |
| 🌐 15 ngôn ngữ giao diện | Cài đặt, các bảng trên bàn phím và ghi chú bản dựng đều theo ngôn ngữ bạn chọn cho TKey. |
| 🔒 Không có quyền Internet | TKey không xin quyền Internet của Android, nên những gì bạn gõ không thể rời khỏi máy. Ghi chú, gõ tắt và từ đã học chỉ nằm trên điện thoại. Bạn tự kiểm tra được trong Cài đặt Android › Ứng dụng › TKey › Quyền. |

<p align="center"><img src="docs/images/no-permissions.jpg" width="260" alt="Màn hình Quyền ứng dụng của Android cho TKey: không có quyền nào được cấp, cũng không có quyền nào bị từ chối."><br><sub>Màn hình Quyền ứng dụng của Android cho TKey: không có quyền nào được cấp, cũng không có quyền nào bị từ chối.</sub></p>

<!-- tkey-news-1.0.42 -->
## Có gì mới trong 1.0.42

Chọn một trong ba kiểu gõ: Telex, VNI, hoặc kiểu hỗn hợp **Telex + VNI** (gõ lẫn cả hai kiểu trong cùng một lúc). Dòng "Kiểu gõ" trên bàn phím cho biết đang dùng kiểu nào, nên không còn phải đoán. Khi chọn kiểu gõ trong Cài đặt, bàn phím tự sang tiếng Việt, hoặc bạn đặt giữ nguyên EN/VI.

Tùy chọn thử nghiệm **Tự đóng mũ**: iê, ươ, uô tự đóng (tieng1 ra tiếng), bớt phím phải bấm. Vào Phòng gõ thử để trải nghiệm ngay cả khi chưa bật, ưng thì mới bật để dùng thật. Chưa biết gõ Telex hoặc VNI thì nên Học gõ chuẩn trước nhé.

## 🆕 Có gì mới ở 1.0.42

🎬 **Video trải nghiệm**: [Xem video trải nghiệm cài mới và tính năng TKey 1.0.42 (MP4, 04:43)](https://github.com/tuannvbg/TKey/releases/download/v1.0.42/G1REC_2026_1227_015903.mp4)

- **Chuyển kiểu gõ nhanh & Báo kiểu gõ**: Menu chuyển đổi tức thì giữa Telex, Simple Telex 1 & 2, VNI, và Telex + VNI; kèm dòng thông báo kiểu gõ thích ứng theme.
- **Phòng học gõ tiếng Việt**: 19 bài luyện gõ trực quan có phím mẫu hướng dẫn, tự động bật bàn phím khi vào và hoàn trả kiểu gõ cũ khi thoát.
- **Phòng gõ thử Tự đóng mũ thử nghiệm**: Thử gõ các vần phức tạp (`tiếng`, `người`, `rượu`) không cần gõ dấu mũ; chuyển đổi nhanh giữa tab Telex và VNI ngay trong phòng.
- **Lễ hội & Pháo hoa rực rỡ**: 18 lễ hội Việt Nam và quốc tế với pháo hoa đại cảnh, chữ vàng ánh kim và lời chúc 15 ngôn ngữ.
- **Bật/tắt dòng báo kiểu gõ theo từng lễ hội**: Tùy chỉnh hiển thị dòng trạng thái độc lập cho từng lễ hội và hiệu ứng mùa.

<p align="center"><img src="docs/images/16-festive-fireworks-2027.jpg" width="260" alt="Hiệu ứng pháo hoa Chúc mừng năm mới 2027 trong TKey"><br><sub>Hiệu ứng pháo hoa rực rỡ và lời chúc lễ hội trên TKey.</sub></p>

<table>
<tr>
  <td align="center" width="25%"><img src="docs/images/17-learn-typing.jpg" width="180" alt="Học gõ tiếng Việt"><br><sub>Học gõ tiếng Việt</sub></td>
  <td align="center" width="25%"><img src="docs/images/18-room-trial-telex.jpg" width="180" alt="Phòng gõ thử (Telex)"><br><sub>Phòng gõ thử (Telex)</sub></td>
  <td align="center" width="25%"><img src="docs/images/19-room-trial-vni.jpg" width="180" alt="Phòng gõ thử (VNI)"><br><sub>Phòng gõ thử (VNI)</sub></td>
  <td align="center" width="25%"><img src="docs/images/20-typing-status-vni.jpg" width="180" alt="Báo kiểu gõ & VNI"><br><sub>Báo kiểu gõ & VNI</sub></td>
</tr>
</table>

## 🆕 Có gì mới ở 1.0.41

- Máy tính nhẩm trên thanh gợi ý, có thông báo lỗi dễ hiểu.
- Công cụ đổi hoa/thường và bỏ dấu cho văn bản đang bôi đen.
- Chọn ngôn ngữ riêng cho từng ứng dụng.
- Chữ dài trên thanh gợi ý chạy ngang, ô cụm từ dài trượt được, thêm ô NOTE.
- Thanh trượt "Cảm giác gõ" và hàng phím cho lập trình viên.
- Kiểu gõ VNI.

<p align="center"><img src="docs/images/15-vni-typing-style.jpg" width="260" alt="Chọn VNI trong mục Kiểu gõ (Typing style), cùng Telex và Simple Telex."><br><sub>Chọn VNI trong mục Kiểu gõ (Typing style), cùng Telex và Simple Telex.</sub></p>

## 📸 Ảnh chụp màn hình

<table>
<tr><td align="center" width="33%"><img src="docs/images/01-telex.jpg" width="200" alt="Gõ Telex"><br><sub>Gõ Telex</sub></td><td align="center" width="33%"><img src="docs/images/02-strip-emoji.jpg" width="200" alt="Emoji trên dải gợi ý"><br><sub>Emoji trên dải gợi ý</sub></td><td align="center" width="33%"><img src="docs/images/03-emoji-panel.jpg" width="200" alt="Bảng emoji"><br><sub>Bảng emoji</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/03b-emoji-large.jpg" width="200" alt="Emoji cỡ lớn"><br><sub>Emoji cỡ lớn</sub></td><td align="center" width="33%"><img src="docs/images/04-my-emoji.jpg" width="200" alt="Emoji của tôi"><br><sub>Emoji của tôi</sub></td><td align="center" width="33%"><img src="docs/images/05-notes.jpg" width="200" alt="Ghi chú"><br><sub>Ghi chú</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/06-clipboard.jpg" width="200" alt="Bảng nhớ tạm"><br><sub>Bảng nhớ tạm</sub></td><td align="center" width="33%"><img src="docs/images/07-shortcuts.jpg" width="200" alt="Gõ tắt"><br><sub>Gõ tắt</sub></td><td align="center" width="33%"><img src="docs/images/08-themes.jpg" width="200" alt="Giao diện"><br><sub>Giao diện</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/09-apps-off.jpg" width="200" alt="Ứng dụng tắt TKey"><br><sub>Ứng dụng tắt TKey</sub></td><td align="center" width="33%"><img src="docs/images/10-phrases.jpg" width="200" alt="Gợi ý cụm từ"><br><sub>Gợi ý cụm từ</sub></td><td align="center" width="33%"><img src="docs/images/11-about-credits.jpg" width="200" alt="Giới thiệu và ghi công"><br><sub>Giới thiệu và ghi công</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/12-one-handed-left.jpg" width="200" alt="Chế độ một tay: Trái"><br><sub>Chế độ một tay: Trái</sub></td><td align="center" width="33%"><img src="docs/images/13-one-handed-right.jpg" width="200" alt="Chế độ một tay: Phải"><br><sub>Chế độ một tay: Phải</sub></td><td align="center" width="33%"><img src="docs/images/14-settings-keyboard.jpg" width="200" alt="Âm thanh phím · Cỡ bàn phím · Chế độ một tay"><br><sub>Âm thanh phím · Cỡ bàn phím · Chế độ một tay</sub></td></tr>
</table>

## 🌐 15 ngôn ngữ giao diện

Chọn ngôn ngữ của TKey trong cài đặt.

<table>
<tr><td align="center" width="33%"><a href="README.vi.md"><img src="docs/images/lang-vi.jpg" width="200" alt="Tiếng Việt"></a><br><sub>🇻🇳 <a href="README.vi.md">Tiếng Việt</a></sub></td><td align="center" width="33%"><a href="README.md"><img src="docs/images/lang-en.jpg" width="200" alt="English"></a><br><sub>🇬🇧 <a href="README.md">English</a></sub></td><td align="center" width="33%"><a href="README.zh.md"><img src="docs/images/lang-zh.jpg" width="200" alt="中文"></a><br><sub>🇨🇳 <a href="README.zh.md">中文</a></sub></td></tr>
<tr><td align="center" width="33%"><a href="README.ru.md"><img src="docs/images/lang-ru.jpg" width="200" alt="Русский"></a><br><sub>🇷🇺 <a href="README.ru.md">Русский</a></sub></td><td align="center" width="33%"><a href="README.fr.md"><img src="docs/images/lang-fr.jpg" width="200" alt="Français"></a><br><sub>🇫🇷 <a href="README.fr.md">Français</a></sub></td><td align="center" width="33%"><a href="README.de.md"><img src="docs/images/lang-de.jpg" width="200" alt="Deutsch"></a><br><sub>🇩🇪 <a href="README.de.md">Deutsch</a></sub></td></tr>
<tr><td align="center" width="33%"><a href="README.uk.md"><img src="docs/images/lang-uk.jpg" width="200" alt="Українська"></a><br><sub>🇺🇦 <a href="README.uk.md">Українська</a></sub></td><td align="center" width="33%"><a href="README.cs.md"><img src="docs/images/lang-cs.jpg" width="200" alt="Čeština"></a><br><sub>🇨🇿 <a href="README.cs.md">Čeština</a></sub></td><td align="center" width="33%"><a href="README.ja.md"><img src="docs/images/lang-ja.jpg" width="200" alt="日本語"></a><br><sub>🇯🇵 <a href="README.ja.md">日本語</a></sub></td></tr>
<tr><td align="center" width="33%"><a href="README.ko.md"><img src="docs/images/lang-ko.jpg" width="200" alt="한국어"></a><br><sub>🇰🇷 <a href="README.ko.md">한국어</a></sub></td><td align="center" width="33%"><a href="README.km.md"><img src="docs/images/lang-km.jpg" width="200" alt="ខ្មែរ"></a><br><sub>🇰🇭 <a href="README.km.md">ខ្មែរ</a></sub></td><td align="center" width="33%"><a href="README.lo.md"><img src="docs/images/lang-lo.jpg" width="200" alt="ລາວ"></a><br><sub>🇱🇦 <a href="README.lo.md">ລາວ</a></sub></td></tr>
<tr><td align="center" width="33%"><a href="README.hi.md"><img src="docs/images/lang-hi.jpg" width="200" alt="हिन्दी"></a><br><sub>🇮🇳 <a href="README.hi.md">हिन्दी</a></sub></td><td align="center" width="33%"><a href="README.ta.md"><img src="docs/images/lang-ta.jpg" width="200" alt="தமிழ்"></a><br><sub>🇮🇳 <a href="README.ta.md">தமிழ்</a></sub></td><td align="center" width="33%"><a href="README.be.md"><img src="docs/images/lang-be.jpg" width="200" alt="Беларуская"></a><br><sub>🇧🇾 <a href="README.be.md">Беларуская</a></sub></td></tr>
</table>

## ⌨️ Kiểu gõ và ngôn ngữ bàn phím

Chọn kiểu gõ (Telex, Telex đơn giản, VNI hoặc Telex + VNI) nghĩa là bạn muốn gõ tiếng Việt, nên TKey chuyển bàn phím sang **VI** ngay. Bạn không cần bấm thêm nút EN/VI.

<table>
<tr><td align="center" width="25%"><img src="docs/images/style-1-en-telex.jpg" width="170" alt="Cài đặt và bàn phím đều ở EN, kiểu gõ Telex"><br><sub>1. Cả hai ở EN, kiểu gõ Telex</sub></td><td align="center" width="25%"><img src="docs/images/style-2-menu.jpg" width="170" alt="Menu Kiểu gõ (Typing style)"><br><sub>2. Mở Kiểu gõ (Typing style)</sub></td><td align="center" width="25%"><img src="docs/images/style-3-vni-switches-to-vi.jpg" width="170" alt="Chọn VNI, bàn phím sang VI"><br><sub>3. Chọn VNI: bàn phím sang VI</sub></td><td align="center" width="25%"><img src="docs/images/style-4-typing-vietnamese.jpg" width="170" alt="Gõ Việt Nam bằng kiểu gõ VNI"><br><sub>4. Gõ tiếng Việt ngay</sub></td></tr>
</table>

- Bàn phím theo thiết lập ngay cả khi đang hiện trên màn hình.
- Kiểu gõ và ngôn ngữ vẫn là hai thiết lập riêng: bạn về EN bằng một lần chạm, và kiểu gõ được giữ để dùng khi quay lại VI.
- Chuyển bàn phím sang VI thì luôn gõ theo kiểu gõ đã chọn (Telex hay VNI), giống bộ gõ tiếng Việt trên máy tính.
- Ứng dụng giữ một ngôn ngữ riêng (ngôn ngữ theo ứng dụng) không bị ảnh hưởng.

## 🔄 Tự chuyển Anh/Việt

Công tắc **Tự chuyển Anh/Việt** trong cài đặt điều khiển toàn bộ việc tự đổi ngôn ngữ khi gõ:

- **Bật:** bàn phím tự chuyển sang tiếng Anh khi bạn gõ một từ tiếng Anh (ví dụ gõ `ww` rồi dấu cách), và chuyển lại khi cần. Mục **Tạm dừng 5 giây** giúp tạm ngưng việc này sau khi bạn tự đổi ngôn ngữ bằng tay.
- **Tắt:** bàn phím **không bao giờ** tự đổi ngôn ngữ. Mục Tạm dừng bị làm mờ vì không còn tác dụng. Khi đó, theo kiểu Telex chuẩn, `ww` ra một chữ "w" (gõ `www` để ra "ww").
- Mục **Tiếng Anh cho web, email** là cài đặt riêng: bật thì ô địa chỉ web và email luôn dùng tiếng Anh, bất kể công tắc tự chuyển.

## 📱 Nền tảng

- **Android:** đang được phát triển và thử nghiệm thực tế.
- **iOS và macOS:** thư mục tương ứng trong repo là mã kế thừa từ Vikey, **chưa được TKey chỉnh sửa hay kiểm thử**. Mình không có máy Mac hay Linux, nên sẽ thử trên iPhone của bạn bè khi có thể. Bạn nào có thiết bị và muốn giúp thì rất hoan nghênh.

## 📥 Tải và cài đặt

Tải file APK trong mục Assets của bản phát hành mới nhất tại [Releases](../../releases). Sau khi cài, vào Cài đặt của điện thoại, bật bàn phím TKey và chọn làm bàn phím đang dùng.

## 🛡️ Cảnh báo của Play Protect

TKey chưa có trên Google Play, nên lần cài đầu tiên Google Play Protect có thể hiện các màn hình dưới đây. Với ứng dụng mới mà Play Protect chưa từng thấy thì đây là chuyện bình thường:

1. **Nên quét ứng dụng** (trên ảnh là "App scan recommended"): Play Protect đề nghị gửi file APK cho Google quét bảo mật. Bấm **Quét ứng dụng** ("Scan app").
2. **Ứng dụng này có vẻ an toàn** (trên ảnh là "This app looks safe"): sau khi quét xong, bấm **Cài đặt** ("Install").

<p>
<img src="docs/images/play-protect-scan.jpg" width="260" alt="Play Protect đề nghị quét TKey">
<img src="docs/images/play-protect-safe.jpg" width="260" alt="Play Protect: ứng dụng này có vẻ an toàn">
</p>

Bạn cũng có thể tự kiểm tra: mã nguồn công khai ngay trong repo này, các file APK trong Releases được GitHub Actions dựng từ chính mã nguồn đó, và đều được ký bằng khóa có SHA-256 ghi bên dưới.

## 🐞 Góp ý và báo lỗi

Mở [Issues](../../issues/new) trên GitHub (cần tài khoản GitHub). Hãy ghi rõ phiên bản (xem ở cuối màn hình cài đặt TKey) và các bước tái hiện.

## 🙏 Ghi công và giấy phép

- Vikey, thiết kế và phát triển bởi Tony Dinh.
- OpenKey, bởi Tuyen Mai.
- TKey, nhánh độc lập của Tuấn Nguyễn (@tuannvbg): phát triển Android, các tính năng mới được vibe-coding cùng Perplexity AI.
- Mã nguồn theo giấy phép **GPL-3.0**; TKey cũng phát hành theo GPL-3.0. Xem file `LICENSE`.
- Hindi, Tamil và Belarus được thêm vào để tri ân các nhà sáng lập Perplexity AI (Aravind Srinivas, Denis Yarats, Johnny Ho và Andy Konwinski), những người có nguồn gốc gắn với Ấn Độ và Belarus.

## 🔐 Chữ ký chính thức

Mọi bản APK TKey phát hành trên GitHub Releases đều được ký bằng cùng một khóa.

SHA-256: `60:EF:A6:9B:33:24:9F:DD:69:11:46:2B:F9:50:E9:AD:5B:92:EE:46:5E:91:65:A6:0B:6F:58:33:92:78:7E:A2`
