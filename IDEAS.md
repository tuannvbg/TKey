# TKey: danh sách ý tưởng

TKey là bản mod không chính thức của Vikey (Tony Dinh), nền tảng OpenKey (Tuyen Mai). Tính năng mới do Tuấn Nguyễn đưa ý tưởng và thử, viết code cùng Perplexity AI.

Trạng thái: `ý tưởng` · `đang làm` · `chờ thử` · `xong`
Nền tảng: A = Android, I = iOS, D = Windows, macOS, Linux (máy tính)

## Đã làm

| Ý tưởng | Trạng thái | Nền tảng | Ghi chú |
|---|---|---|---|
| Theme bàn phím | chờ thử (1.0.36) | A, I | Tự động + 10 màu; chọn trong Cài đặt và nút áo ở khung emoji. Trên máy tính chỉ áp dụng cho cửa sổ Cài đặt. |
| Hàng phím số bật tắt | chờ thử (1.0.36) | A, I | Bật trong Cài đặt; các trang 123 và ký hiệu giữ hàng số như Laban Key. Không dùng khi xoay ngang. |
| Cờ quốc gia trong tìm emoji | xong | A | Gõ "Việt Nam", "Vietnam", "VN" đều ra 🇻🇳. |
| Hiệu ứng mùa khi gõ | chờ thử (1.0.42) | A | Tuyết, Pháo hoa, Hoa anh đào, Confetti; **Tự động** theo lịch dương và âm; nút "Tắt hôm nay"; chọn vùng hiệu ứng (dải gợi ý, toàn bàn phím, tràn lên trên). Đã thấy tuyết chạy đúng trên máy ngày 25/12. |
| Hiệu ứng ngày lễ + lời chúc | chờ thử (1.0.43) | A | Dàn pháo hoa nhiều đợt, số năm (2027) xếp bằng tia lửa vào Tết Dương lịch (29/12–2/1) và Tết Âm lịch; lời chúc theo ngôn ngữ giao diện, 15 ngôn ngữ. Máy thiếu font thì lời chúc hiện tiếng Anh kèm ghi chú ở Cài đặt (sửa nhỏ, chưa nâng phiên bản). |

## Đang chờ làm trên Android

| Ý tưởng | Trạng thái | Ghi chú |
|---|---|---|
| Từ điển cá nhân tự học | ý tưởng | Nhớ từ và cả cụm nhiều từ ("TDP", "TP Bắc Ninh"). Học cục bộ, có quản lý và xóa, bỏ qua ô mật khẩu và ô nhạy cảm. Cần đọc `SuggestLM.kt` và `NextWords.kt` để chọn cách đưa vào dải gợi ý. |
| Thống kê kiểu Laban | ý tưởng | Mục riêng cuối Cài đặt. Chỉ lưu số liệu cục bộ, không lưu nội dung đã gõ. Công thức tiết kiệm phím chưa chốt. |
| Profiles | ý tưởng | Cục bộ trước; tách ghi chú, gõ tắt, thiết lập, từ học, thống kê; xuất nhập theo profile; có thể tự đổi theo app. Đăng nhập, đồng bộ Gmail để sau. Clipboard nhạy cảm cần xử lý cẩn thận. |
| Tự tạo theme riêng | ý tưởng | Sau khi theme có sẵn chạy ổn. |

| Âm phím cách ngẫu nhiên | ý tưởng | Mỗi lần bấm chọn ngẫu nhiên trong 2–3 biến thể (mưa, sóng, chim) để không lặp y hệt; sửa `SpaceFeedback.play`. |
| Thanh âm lượng riêng phím cách | ý tưởng | Lưu `SPACE_VOLUME` trong Prefs; truyền vào `SoundPool.play` thay cho mức 0.9f cố định. |
| Tôn trọng chế độ im lặng | ý tưởng | Đọc `AudioManager.ringerMode`; máy đang Silent/Vibrate thì tự chuyển rung hoặc tắt tiếng. |
| Âm theo ngôn ngữ gõ | ý tưởng | Bộ âm khác nhau cho VI/EN (hoặc tắt theo ngôn ngữ), đọc `prefs.language` khi play. |
| Fade-out cuối âm dài | ý tưởng | Nhân đường bao giảm ~30ms cuối trong synth() để hết tiếng tách ở thunder/waves. |
| Gói âm thanh cuộc sống | ý tưởng | Thêm bàn phím cơ, giọt nước, chuông gió — vẫn tổng hợp bằng code, không cần file âm. |

## Đổ bộ sang nền tảng khác (sau khi Android đủ tính năng)

| Ý tưởng | Trạng thái | Ghi chú |
|---|---|---|
| iOS | ý tưởng | Bàn phím cảm ứng như Android nên theme, hàng số, từ học, thống kê đều áp dụng được. Cần máy Mac và tài khoản Apple Developer để cài thử. |
| Windows, macOS, Linux | ý tưởng | Không có bàn phím cảm ứng: theme chỉ cho cửa sổ Cài đặt. Từ học, thống kê, profiles cần xem lại cho bản máy tính. Làm từng nền tảng, bắt đầu từ nền tảng có máy để thử. Build bằng GitHub Actions. |

## Việc quản lý

- Mỗi bản phát hành chỉ làm một đến ba tính năng, thử vài ngày rồi mới đi tiếp.
- Ghi công trong ghi chú phát hành: hàng phím số bắt nguồn từ ý kiến của tuannvbg gửi cho Vikey (issue về hàng số cố định, ngày 3/11) và lấy cảm hứng từ Laban Key.
- Dự án font cờ cho Windows (`colrv1_flag_forge`) là repo riêng, không thuộc TKey.

## Ý tưởng mới (ghi nhanh, sắp xếp sau)

### Mùa lễ hội mở rộng: đại sứ văn hóa (ghi 25/12/2026, brainstorm cùng Gemini)

Tầm nhìn: TKey đưa văn hóa Việt Nam ra quốc tế. Khi người dùng gõ bằng ngôn ngữ khác, lễ Việt Nam hiện kèm lời chúc bằng chính ngôn ngữ đó.

| Ý tưởng | Trạng thái | Ghi chú |
|---|---|---|
| Phạm vi lễ hội | ý tưởng | Dropdown trên đầu màn Lễ hội và pháo hoa: Tất cả (Việt Nam, quốc tế, quốc khánh) / Chỉ lễ Việt Nam / Tắt. Giữ nguyên công tắc từng lễ. |
| Quốc khánh nước bạn | ý tưởng | Mặc định **tắt**. Người dùng tự chọn nước, không đoán theo ngôn ngữ (tiếng Anh dùng ở Mỹ, Anh, Ấn Độ, Úc; Tamil ở Ấn Độ, Sri Lanka, Singapore). Ngày đã đối chiếu: Belarus 3/7, Campuchia 9/11, Séc 28/10, Lào 2/12; Nhật 11/2 là Ngày Kiến quốc; Hàn 15/8 là Ngày Giải phóng (Quốc khánh chính thức của Hàn là 3/10). |
| Cờ và emoji trong lời chúc | ý tưởng | Máy có glyph thì dùng emoji của font; máy không có thì vẽ hình bằng mã (xem mục dưới). Làm cả cho bản Windows sau này, vì Windows không có cờ emoji. |
| Mô tả ngắn từng lễ | ý tưởng | Một dòng dưới mỗi thẻ trong màn Lễ hội và pháo hoa (thay cho "bấm vào dải để xem ý nghĩa", vì dải nằm chung vùng hàng gợi ý, dễ bấm nhầm). |
| Tạm dừng khi bật tiết kiệm pin | ý tưởng | Đọc `PowerManager.isPowerSaveMode`; dừng animation, giữ chữ. |
| Hình riêng cho từng lễ | ý tưởng | Đèn lồng và trăng Trung thu, bong bóng 1/6, hoa sen, trống đồng Giỗ Tổ, sao vàng 30/4. Vẽ bằng mã, làm dần từ 1.0.44. |
| Lời chúc ngắn | ý tưởng | Tối đa khoảng 40 ký tự; rút gọn các câu dài. |

#### Cờ và emoji: máy nào không có thì vẽ bằng mã

- Lời chúc ghi emoji như một ký hiệu (ví dụ cờ theo mã quốc gia, đèn lồng, bong bóng), không gõ thẳng ký tự emoji vào chuỗi.
- Khi vẽ: hỏi `Paint.hasGlyph` cho từng ký hiệu (kết quả lưu lại theo chuỗi). Có glyph thì vẽ emoji của font như thường. Không có thì vẽ hình bằng canvas ở đúng chỗ đó.
- Hình dự phòng làm theo thứ tự: cờ Việt Nam chính xác (nền đỏ, sao vàng năm cánh), rồi 🎆 🏮 🎈 🌸 ❄️ bằng nét vẽ đơn giản, rồi các cờ khác chỉ khi vẽ đúng được.
- Hàm kiểm tra font hiện tại (`canDraw`) chỉ xét chữ cái, nên chưa bắt được emoji thiếu; cần mở rộng.


Cập nhật 25/12/2026. Ý nào được chọn thì chuyển sang `ROADMAP.md`.

- Hiệu ứng riêng cho từng ngày lễ: lồng đèn Trung thu, tim Valentine, cờ đỏ sao vàng ngày 2/9.
- Đếm ngược tới Giao thừa trên dải gợi ý (29–31/12).
- Sinh nhật người dùng tự nhập (lưu trên máy): bắn pháo hoa và chúc mừng.
- Hiệu ứng tự giảm khung hình hoặc tắt khi pin yếu / chế độ tiết kiệm pin (cần đo pin sau vài ngày chạy 1.0.43).
- Cho bật/tắt từng ngày lễ; thêm lời chúc cho ngày lễ khác (Phục sinh, Diwali, Chuseok...), nhờ người bản ngữ kiểm lời dịch.
- Nhờ người bản ngữ xem lại lời chúc tiếng Khmer, Lào, Tamil.
- Chip dán nhanh OTP/link, thiết kế để không lộ nội dung nhạy cảm (đã có trong `ROADMAP.md`, 1.1.x).

### Thời tiết và bầu trời (25/12/2026)

| Ý tưởng | Trạng thái | Ghi chú |
|---|---|---|
| Hiệu ứng nắng, mưa, giông, bão, bình minh, hoàng hôn | ý tưởng | Ý của Tuấn Nguyễn. Gom lại sáu hiệu ứng (sấm, chớp và giông là một). Xem mục 1.0.44 trong `ROADMAP.md`. |
| Bình minh và hoàng hôn tự bật theo giờ | ý tưởng | Tùy chọn, **mặc định tắt** (anh Tuấn chốt). Tính xấp xỉ theo ngày, không cần quyền vị trí; lễ hội được ưu tiên hơn. |
| Chớp an toàn cho mắt | ý tưởng | Thưa, dịu, không nhấp nháy dồn; tắt khi giảm chuyển động hoặc tiết kiệm pin. |
### Ý đã chốt ngày 25/12/2026 (ý của Tuấn Nguyễn và Perplexity AI)

| Ý tưởng | Trạng thái | Ghi chú |
|---|---|---|
| Nút chúc nhanh ngày lễ | ý tưởng | Ô "Chúc" trên dải gợi ý đúng ngày lễ, chèn lời chúc theo ngôn ngữ gõ, kèm cờ hoặc emoji lễ. Ưu tiên làm sớm. |
| Gõ từ khóa ra hiệu ứng ngắn | ý tưởng | "mưa", "Tết", "sinh nhật". Ưu tiên làm sớm. |
| Chia sẻ cấu hình | ý tưởng | Theme, hiệu ứng, gõ tắt; file hoặc mã ngắn, nhập trên máy bạn bè. Ưu tiên làm sớm. |
| Đếm ngược ngày thường | ý tưởng | "Còn N ngày nữa là Tết"; dùng lại bộ đếm ngược năm mới; có thể tắt. |
| Ngày riêng của người dùng | ý tưởng | Sinh nhật, kỷ niệm; đến ngày thì nổ pháo hoặc confetti; chỉ lưu trên máy. Năm sinh là tùy chọn. |
| Kiểm tra ngày sinh | ý tưởng | Trên 90 tuổi: xác nhận. Trên 100: cảnh báo mạnh, xác nhận lần hai. Trên 122: không nhận (kỷ lục đã xác minh là Jeanne Calment, 122 năm 164 ngày). Ngày tương lai: không nhận. Do Tuấn Nguyễn đề ra. |
| Âm thanh đi kèm hiệu ứng | ý tưởng | Mưa nhẹ, sấm xa, pháo nhỏ; tạo bằng code; mặc định tắt; theo chế độ im lặng. |
| Theme theo mùa | ý tưởng | Gợi ý trong dịp lễ, không tự đổi khi chưa được đồng ý. |
| Gõ tắt ngày âm `{lunar}` | ý tưởng | Dùng lại phần tính lịch âm đã có cho lễ hội. |
### Câu hay trên bàn phím (26/12/2026, ý của Tuấn Nguyễn)

| Ý tưởng | Trạng thái | Ghi chú |
|---|---|---|
| Hiện tục ngữ, ca dao, danh ngôn ngẫu nhiên trên dải hiệu ứng | ý tưởng | Tùy chọn trong Cài đặt, mặc định tắt. Chung khung và lớp chữ với lời chúc lễ hội; lễ hội được ưu tiên. |
| Câu của ngày và chế độ ngẫu nhiên | ý tưởng | Câu của ngày theo ngày dương (366 câu); ngẫu nhiên dùng túi xáo. Lọc theo loại câu. |
| Bộ 366 câu `quotes_vi` | đang soạn | Tục ngữ và ca dao ghi nguồn dân gian; danh ngôn của tác giả đã mất trên 50 năm, tự dịch. Còn 21 câu cần kiểm tra nguồn gốc. |
### Telex + VNI và Học gõ (26/12/2026, ý của Tuấn Nguyễn)

| Ý tưởng | Trạng thái | Ghi chú |
|---|---|---|
| Kiểu gõ Telex + VNI | chờ thử (nhánh `vni`) | Có tiền lệ ở VKey, AVIM, Sigma. Đã có bộ thử trong `Android/Tests/hybrid`. |
| Mục Học gõ tiếng Việt trong Cài đặt | chờ thử (nhánh `vni`) | Chọn Telex hoặc VNI, gõ từng dòng, thấy phím cần bấm. Một chạm chuyển sang Telex + VNI nếu kiểu đang chọn không hợp. Bài Gõ kết hợp để sau. |
### Tự đóng mũ và Phòng gõ thử (26/12/2026, ý của Tuấn Nguyễn)

| Ý tưởng | Trạng thái | Ghi chú |
|---|---|---|
| Tự đóng mũ (Smart Telex, Smart VNI lớp 1 và 2) | chờ thử (nhánh `vni`) | Từ bảng đặc tả; sửa lại vì `uo` có hai dạng thật, chọn theo bảng từ. |
| Phòng gõ thử có điểm | chờ thử (nhánh `vni`) | 10 dòng, điểm theo tỉ lệ dòng đúng, kèm thời gian và tốc độ. Có thể thêm nhiều bộ dòng và bảng điểm cao. |
## Đề xuất sau khi rà code 1.0.37 (23/12/2026)

Đã rà `tkey-android-code.zip`. Đã có sẵn trong code (không cần làm lại): gõ tắt (`ShortcutStore`), lịch sử clipboard có ghim (`ClipStore`, 30 mục, ghim 10), từ đã học có màn quản lý (`LearnedWordsDialog`), theme bàn phím, ghi chú, và các công tắc xuất nhập cho ghi chú, gõ tắt, từ đã học.

### Dọn trước (làm trong 1.0.38)

| Ý tưởng | Trạng thái | Ghi chú |
|---|---|---|
| Đưa chuỗi mới vào `strings.xml` | ý tưởng | Cụm riêng, kích thước emoji trong `MainScreen.kt` đang viết cứng kiểu `if (vi) ... else ...`, chỉ chứa được hai ngôn ngữ. Chuyển sang `values/` và `values-vi/`; sau này thêm `values-zh`, `values-ru` và khai báo trong `locales_config.xml`. |
| Test cho kho dữ liệu người dùng | ý tưởng | Đã có test `Idioms`, `UserEmoji`, `UserWords`. Thiếu `ShortcutStore`, `ClipStore`, `NotesStore`, nhất là nhập và xuất, vì lỗi ở đây làm mất dữ liệu người dùng. |
| Tách phần dựng ô gợi ý | ý tưởng | `VikeyIME.kt` dài 1.338 dòng, `updateSuggestions` nhiều nhánh (cụm, emoji, lọc tiếng Anh). Tách thành file riêng cho dễ sửa. |

### Tính năng mới

| Ý tưởng | Trạng thái | Ghi chú |
|---|---|---|
| Chỉnh độ cao bàn phím | ý tưởng | Hiện chiều cao tính cố định trong `KeyboardView`. Cho kéo chỉnh độ cao, cân nhắc thêm chế độ một tay. |
| Tùy chỉnh dải gợi ý | ý tưởng | Chọn ô nào hiện (bánh răng, emoji, số ô chữ), thay vì chỉ một công tắc bánh răng. |
| Sao lưu một nút | ý tưởng | Gộp cụm riêng, emoji riêng, gõ tắt, ghi chú, từ đã học và cài đặt vào một file. Cần đọc lại phần xuất trong `MainScreen.kt` trước khi làm. |
