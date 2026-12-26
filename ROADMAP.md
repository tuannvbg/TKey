# 🗺️ TKey Roadmap & Ideas

Cập nhật: 25/12/2026 · Bản mới nhất đã phát hành: **1.0.41** · Đã đẩy lên nhánh `dev` (chờ phát hành): **1.0.42, 1.0.43** · Kế tiếp: **1.0.44**

Mỗi tính năng người dùng nhìn thấy được phải kèm: chuỗi giao diện đủ **15 ngôn ngữ**, một dòng ghi chú bản dựng (`bn_...`, cuối màn About), mục trong README/Pages và ảnh minh họa nếu cần.

## Đã phát hành 1.0.42 — Lễ hội và pháo hoa
Ngày 25/12/2026. Gộp từ nhánh `dev`, build xanh trên GitHub Actions.

- Pháo hoa TKey: pháo nở theo nhịp gõ, chữ nhỏ ở hai góc trên để không che hàng gợi ý.
- Bộ chọn kiểu pháo hoa trong Cài đặt: Cơ bản, Nâng cao, TKey, Ngẫu nhiên, có khung xem thử chạy thật.
- Màn Lễ hội và pháo hoa: mỗi lễ một thẻ có xem thử và công tắc bật/tắt riêng.
- 18 lễ hội: Tết và đếm ngược Giao thừa, Năm mới, Giáng sinh, Valentine, 8/3, Giỗ Tổ 10/3 âm, 30/4, 1/5, 1/6, Vu Lan, Trung thu, 2/9, 20/10, 20/11, 22/12, 27/7, 24/11, mùa xuân.
- Hình Tết: hoa mai, hoa đào và con giáp của năm, màu vàng đỏ.
- Lời chúc 15 ngôn ngữ cho từng lễ, tự chọn bản tiếng Anh khi font máy không vẽ được chữ.
- Chuỗi giao diện mới đủ 15 ngôn ngữ, kèm `check_strings.py` kiểm tra XML và `%s` trước khi push.

---

## ✅ Đã phát hành · 1.0.38
- 🌐 15 ngôn ngữ giao diện (thêm Hindi, Tamil, Belarus để tri ân các nhà sáng lập Perplexity AI)
- 🗣️ Bàn phím, ghi chú, bảng emoji và lời mời đánh giá theo ngôn ngữ đã chọn
- 📜 Ghi chú bản dựng và ghi công trong About, dịch đủ 15 ngôn ngữ
- 🚫 Ứng dụng tắt TKey (gõ thường)
- 💡 Dải gợi ý gọn hơn, nút trợ giúp (?) luôn hiện

---

## 🚧 1.0.39 · Xong, chờ phát hành
- [x] ⌨️ **Phím cạnh dấu cách** tùy chọn: chuyển bàn phím (mặc định) / dấu chấm `.` / cài đặt TKey / ghi chú
- [x] 🧩 **Gõ tắt động**: `{date}`, `{time}`, `{clip}` (ngày giờ theo ngôn ngữ đang gõ)
- [x] ↕️ **Trackpad dọc**: trong chế độ con trỏ (giữ phím cách) trượt lên xuống để đổi dòng, chỉ ở ô nhiều dòng
- [x] 🕶️ **Tôn trọng chế độ ẩn danh**: công tắc, mặc định **tắt** (TKey vẫn học trừ ô mật khẩu); bật thì dừng học khi ứng dụng yêu cầu
- [x] 🤚 **Chế độ một tay**: giữ phím emoji để bật/tắt, co bàn phím còn 80% sát trái hoặc phải, hai nút chuyển bên / trả toàn chiều rộng (chỉ khi cầm dọc)
- [x] 📏 **Cỡ bàn phím 5 mức** (3 là mặc định)
- [x] 🔊 **Âm thanh phím** tùy chọn, phát cùng rung (tiếng click riêng của TKey, đã nghe được trên Honor X7c); rung thay bằng nhịp ngắn khi máy không có hiệu ứng tick
- [x] 🏷️ **Nhãn phím cách**: mặc định ghi "TKey", chọn "Tiếng Việt / English" trong dropdown để hiện ngôn ngữ đang gõ
- [x] 🔒 Ghi **"không có quyền Internet"** kèm ảnh màn hình quyền Android vào README và Pages
- [ ] 💾 Cân nhắc `allowBackup="false"` để lời hứa "dữ liệu ở lại trên máy" chặt hơn

---

## ✅ Đã phát hành · 1.0.41
- [x] 🧮 Máy tính nhẩm trên dải gợi ý, thông báo lỗi dễ hiểu; tuỳ chọn nói rõ phép tính sai ở đâu (tắt sẵn)
- [x] 🔠 Đổi hoa/thường và 🅰️ bỏ dấu tiếng Việt cho văn bản bôi đen
- [x] 📱 Ngôn ngữ riêng cho từng ứng dụng
- [x] 🎞️ Chữ dài trên dải gợi ý chạy ngang, ô cụm từ dài trượt, ô NOTE
- [x] 🕹️ Thanh trượt "Cảm giác gõ"
- [x] 🛠️ Hàng phím cho lập trình viên
- [x] ⌨️ Kiểu gõ **VNI**

---

## 🚧 1.0.42 · Xong, chờ phát hành
- [x] ❄️ **Hiệu ứng mùa khi gõ**: Tuyết, Pháo hoa, Hoa anh đào, Confetti; **Tự động** theo lịch dương và âm (Giáng sinh, Năm mới, Tết, Valentine, Trung thu, Quốc khánh, mùa xuân); nút "Tắt hôm nay"
- [x] 🎚️ Vùng hiệu ứng: dải gợi ý / toàn bàn phím / tràn lên trên

## 🚧 1.0.43 · Xong, chờ phát hành
- [x] 🎆 **Hiệu ứng ngày lễ**: dàn pháo hoa nhiều đợt (tên lửa, vòng nổ), số năm (2027) xếp bằng tia lửa vào Tết Dương lịch (29/12–2/1) và Tết Âm lịch (29 tháng Chạp–mùng 3)
- [x] 💬 **Lời chúc theo ngôn ngữ giao diện**, 15 ngôn ngữ, cho Giáng sinh, Năm mới, Tết, Valentine, Trung thu, Quốc khánh, mùa xuân
- [x] 🔤 Sửa nhỏ (chưa nâng phiên bản): máy thiếu font của ngôn ngữ đang chọn thì lời chúc hiện bằng tiếng Anh, có ghi chú ở Cài đặt
- [ ] 🧪 Cần thử trên máy: pin, độ rõ của số năm trên dải 52dp, nhờ người bản ngữ xem lại câu tiếng Khmer, Lào, Tamil

---

## 📋 1.0.44 · Đề xuất, chờ anh Tuấn chốt
- [ ] 🧭 Bảng điều hướng con trỏ: mũi tên, chọn tất cả, sao chép, cắt, dán, Home/End (chuyển từ 1.0.42)
- [ ] 🔢 Nút chuyển numpad 3×4 từ trang số (chuyển từ 1.0.42)
- [ ] ⏳ Tự xóa clipboard chưa ghim theo giờ (đưa lên từ 1.1.x)
- [ ] 🛡️ Danh sách từ ngoại lệ không bỏ dấu (đưa lên từ 1.1.x)

---

## 📋 1.0.43 · Mùa lễ hội mở rộng (dự kiến)
- [ ] 🎚️ Phạm vi lễ hội: Tất cả / Chỉ lễ Việt Nam / Tắt
- [ ] 🏳️ Cờ và emoji trong lời chúc: dùng emoji của máy, máy thiếu thì vẽ hình bằng mã (bắt đầu từ cờ Việt Nam)
- [ ] 📝 Mô tả ngắn cho từng lễ trong màn Lễ hội và pháo hoa
- [ ] 🔋 Tạm dừng hiệu ứng khi bật tiết kiệm pin
- [ ] 🎌 Quốc khánh nước bạn (mặc định tắt, người dùng tự chọn nước)

---

## 🌦️ 1.0.44 · Thời tiết và bầu trời (dự kiến, sau phần cờ và Quốc khánh của 1.0.43)
- [ ] ☀️ **Nắng**: quầng sáng ấm, tia sáng nhẹ, hạt bụi vàng
- [ ] 🌧️ **Mưa**: vạch mưa rơi chéo nhẹ, gợn nước ở đáy dải
- [ ] 🌅 **Bình minh** và 🌇 **Hoàng hôn**: dải màu chuyển, mặt trời nhô hoặc chìm. Bật tự động theo giờ trong ngày là tùy chọn, **mặc định tắt**; người dùng tự bật. Tính xấp xỉ theo ngày, không cần quyền vị trí
- [ ] ⛈️ **Giông** (mưa, sấm, chớp) và 🌀 **Bão** (mưa xiên, lá bay, nền tối dần): làm đợt sau, sau khi thử chớp đã dịu mắt
- Quy tắc: TKey không có Internet nên không biết thời tiết thật; đây là chủ đề người dùng tự chọn, không phải dự báo. Chớp thưa và dịu (không nhấp nháy dồn), tắt khi bật giảm chuyển động hoặc tiết kiệm pin. Vẽ trong dải riêng phía trên hàng gợi ý; lễ hội luôn được ưu tiên hơn.
- Giao diện: mục riêng **Thời tiết và bầu trời** trong màn Lễ hội và pháo hoa, thẻ xem thử và công tắc như lễ hội. Chuỗi đủ 15 ngôn ngữ.

---

## 🎁 Ý đã chốt (25/12/2026) · xếp vào các bản sau 1.0.44
Ưu tiên làm sớm: **nút chúc nhanh**, **gõ từ khóa ra hiệu ứng**, **chia sẻ cấu hình**.
- [ ] 💌 **Nút chúc nhanh ngày lễ**: đúng ngày lễ, dải gợi ý có ô "Chúc" chèn lời chúc theo ngôn ngữ đang gõ, kèm cờ hoặc emoji lễ
- [ ] ⌨️ **Gõ từ khóa ra hiệu ứng ngắn**: "mưa", "Tết", "sinh nhật"...
- [ ] 📤 **Chia sẻ cấu hình** (theme, hiệu ứng, gõ tắt) bằng file hoặc mã ngắn, nhập trên máy bạn bè, không cần mạng
- [ ] ⏳ **Đếm ngược ngày thường** ("Còn 12 ngày nữa là Tết"), có thể tắt
- [ ] 🎂 **Ngày riêng của người dùng** (sinh nhật, kỷ niệm): đến ngày thì nổ pháo hoặc confetti. Chỉ lưu trên máy
- [ ] 🔊 **Âm thanh đi kèm hiệu ứng** (mưa nhẹ, sấm xa, pháo nhỏ), tạo bằng code, mặc định tắt, theo chế độ im lặng của máy
- [ ] 🎨 **Theme theo mùa**: gợi ý trong dịp lễ, không tự đổi khi người dùng chưa đồng ý
- [ ] 🌙 **Gõ tắt ngày âm** `{lunar}` bên cạnh `{date}`, `{time}`
- **Kiểm tra ngày sinh khi nhập** (logic chốt): chỉ cần ngày và tháng để có hiệu ứng, **năm là tùy chọn**; kiểm tra tuổi chỉ khi người dùng nhập năm.
  - Ngày trong tương lai: không nhận.
  - Trên 90 tuổi: hỏi xác nhận ("Bạn chắc chứ?").
  - Trên 100 tuổi: cảnh báo mạnh hơn, buộc xác nhận lần nữa.
  - Trên 122 tuổi: không nhận, vì cao hơn mức cao nhất đã được xác minh (Jeanne Calment, 122 năm 164 ngày).
  - Chuỗi cảnh báo đủ 15 ngôn ngữ; không lưu gì ra ngoài máy.

---

## 💬 Câu hay trên bàn phím (ý của anh Tuấn, 26/12/2026) · cùng đợt với Lịch âm dương
Dùng bộ 366 câu tục ngữ, ca dao và danh ngôn (`quotes_vi`) để hiện trên dải hiệu ứng, cùng khung với lời chúc lễ hội. **Tùy chọn trong Cài đặt, mặc định tắt.**
- [ ] 🔘 Công tắc **Câu hay trên bàn phím** trong phần hiệu ứng; chọn **Câu của ngày** (theo ngày dương, 366 câu) hoặc **Ngẫu nhiên**; lọc theo **Tục ngữ và ca dao / Danh ngôn / Cả hai**
- [ ] 🎞️ Vẽ bằng cùng lớp chữ của lời chúc lễ hội, màu dịu hơn; đổi câu mờ dần, mỗi lần mở bàn phím một câu, để mở lâu thì khoảng 30 giây đổi
- [ ] 🔀 Ngẫu nhiên kiểu **túi xáo**: hết cả bộ mới lặp lại; ngày thì cố định theo ngày
- Quy tắc ưu tiên: lễ hội luôn trước (đúng ngày lễ chỉ hiện lời chúc). Chỉ hiện khi **Vùng hiệu ứng** là Tự động hoặc Tràn lên trên; không hiện ở Dải gợi ý (nhường chỗ cho gợi ý từ) và không hiện ở Toàn bàn phím. Tự động chỉ mở dải riêng khi có hiệu ứng mùa hoặc câu hay.
- Câu dài (khoảng 14 câu trên 80 ký tự; dài nhất 126) xuống hai dòng và thu nhỏ chữ, hoặc chạy ngang như chữ dài trên dải gợi ý. Danh ngôn kèm tên tác giả ở dòng nhỏ.
- Bản đầu chỉ có tiếng Việt: chỉ hiện mục này khi giao diện là tiếng Việt, các ngôn ngữ khác thêm bộ câu riêng sau. Không ghi lại câu đã hiện, không dùng mạng.
- Cùng bộ câu dùng cho ô **Câu của ngày** trong màn Lịch.

---

## ⌨️ Telex + VNI và Học gõ (nhánh `vni`, 26/12/2026)
- [x] Kiểu gõ **Telex + VNI**: phím chữ theo Telex, phím số theo VNI, gõ lẫn trong cùng một từ (engine `vTelexStyle` 4). Kiểu cũ không đổi: 6.000 dòng gõ ngẫu nhiên cho kết quả giống hệt trước
- [x] Bộ thử `Android/Tests/hybrid` (`sh Android/Tests/hybrid/run.sh`): gõ Telex, VNI và kết hợp qua engine thật, gồm cả các dòng của màn học gõ
- [x] Mô tả kiểu gõ trong Cài đặt nhắc đủ VNI và Telex + VNI, 15 ngôn ngữ
- [x] Mục **Học gõ tiếng Việt** trong Cài đặt: chọn Telex hoặc VNI, 19 dòng từ chữ có dấu, dấu thanh đến câu ngắn, phím cần bấm hiện ngay dưới, ô tập thật bằng bàn phím TKey; nếu kiểu gõ đang chọn không hợp thì một chạm chuyển sang Telex + VNI
- [ ] Thử trên máy thật: gõ lẫn cả câu, bật tắt Tự chuyển Anh/Việt, thanh gợi ý; ca nào sai thì thêm vào `cases.tsv`
- [ ] Bài **Gõ kết hợp** trong màn học (`Viet65`, `Viet6j`, `Vieetj` đều ra Việt)
- Còn tồn tại như VNI: `A4` ra `Ã`, `O2` ra `Ò`. Cân nhắc luật riêng nếu gặp nhiều
- Gõ hai dấu cùng loại bằng hai kiểu thì hủy nhau (như Telex gõ `aaa`)

---

## 🧪 Tự đóng mũ (thử nghiệm, nhánh `vni`, 26/12/2026)
- [x] Công tắc **Tự đóng mũ** (mặc định tắt): `ie`, `ye`, `uou` tự thành `iê`, `yê`, `ươu`; `uo` trước c i m n ng p t thành `uô` hay `ươ` theo bảng từ, và dấu thanh gõ sau có thể đổi lựa chọn (`xuong1` ra xuống, `xuong` ra xương). Dấu tự tay gõ không bao giờ bị đổi; từ tiếng Anh (`dietary`, `lieutenant`) trả về nguyên bản
- [x] Đo trên 349 câu: gõ bình thường kết quả giống hệt khi tắt (0 câu khác ở 9 cách gõ); bỏ hết dấu mũ và râu thì đúng 99,8% số từ, còn nhầm khi cả hai dạng đều là từ thật (chuong ra chương, cuoc ra cước)
- [x] Dưới công tắc có lời mời mọi người, cả người đã giỏi Telex hoặc VNI, vào thử, nút Góp ý, và **Phòng gõ thử**: 10 dòng, điểm là tỉ lệ dòng đúng, thời gian và số chữ mỗi phút
- [x] Cảnh báo ⚠️ dưới công tắc và trong Phòng gõ thử: ai chưa biết Telex hoặc VNI đừng thử; nút **Vào học gõ chuẩn** tắt Tự đóng mũ rồi mở bài học. Câu "kiểm tra và gỡ rối thủ công trên máy thật" thêm vào phần giới thiệu, 15 ngôn ngữ
- [x] Học gõ là gõ chuẩn: vào màn học (hay đổi tab) thì Kiểu gõ tự về Telex thuần hoặc VNI thuần theo tab, dù bên ngoài đang chọn Telex + VNI, và Tự đóng mũ tắt; tab Telex không gõ được bằng phím VNI và ngược lại
- [x] Màn học và Phòng gõ thử: ô gõ và nút Tiếp/Bỏ qua cùng một dòng (nút không còn bị bàn phím che), điện thoại nhỏ hơn 600 dp thì giữ máy dọc khi mở hai màn này
- [x] Cuối màn học: không báo tốc độ (tốc độ để Phòng gõ thử, người mới khỏi áp lực), chỉ báo số dòng gõ ngay không cần xóa và lời nhắn nhiều emoji; nút Học lại và nút sang Phòng gõ thử
- [x] Chọn kiểu gõ thì bàn phím sang tiếng Việt ngay (trước đó vẫn EN)
- [x] Dòng báo kiểu gõ ở góc trên bên trái bàn phím ("Kiểu gõ: Telex + VNI + tự đóng mũ"), mặc định bật, tắt được trong Cài đặt; thanh gợi ý cao thêm 14 dp khi bật. Chỉ hiện khi đang ở tiếng Việt (chọn EN thì chỉ ẩn chữ, giữ nguyên chiều cao thanh gợi ý) và không hiện khi có hiệu ứng mùa lễ hội
- [ ] Thử trên máy thật, nhất là khi bật Tự chuyển Anh/Việt; ca nào sai thì thêm vào `cases.tsv`
- [ ] Gõ không dấu thanh vẫn ra `viêt`, `nươc`; cân nhắc hoàn lại khi hết từ nếu từ không có trong bảng
- [ ] Luật tiếp theo trong đặc tả Smart (lớp 3 trở đi): tốc ký phụ âm cuối `g`, `h`, `k`, phụ âm đầu `f`, `j`, `w`, phím `z` đa năng

---

## 🗓️ 1.1.x
- [ ] 🗑️ Vuốt phím xóa theo từ + Hoàn tác
- [ ] 🗂️ Tự động sao lưu JSON (cần chọn thư mục một lần qua SAF, không ghi thẳng vào `Documents`)
- [ ] 🔑 Chip dán nhanh OTP/link (thiết kế riêng để không lộ nội dung nhạy cảm)
- [ ] ✂️ Tách số, link, mã đơn từ tin nhắn dài trong Clipboard
- [ ] 🖼️ Ảnh nền bàn phím (chỉnh mờ, tối) · 🎨 Màu theo hình nền (Android 12+)
- [ ] 👓 Chế độ chữ to, tương phản cao
- [ ] 📊 Thống kê gõ cục bộ · ♻️ Đặt lại từng phần
- [ ] 🧱 Sắp xếp nút trên thanh công cụ · 🔣 Ký tự phụ nhấn giữ mở rộng

---

## 🔭 1.2.x trở đi / cần cân nhắc
- 🧩 Ý từ Laban Key: thanh công cụ gập được, tự thiết kế giao diện (màu, ảnh nền); chế độ thả nổi / trên cao (khó, đụng cửa sổ bàn phím)
- 🎤 Nút micro (nhận diện giọng nói có thể dùng mạng, trái cam kết "không dùng mạng")
- 𝐁 Chữ in đậm/nghiêng Unicode (trình đọc màn hình đọc sai, nhiều font lỗi)
- 🔤 Nạp font emoji `.ttf` ngoài (rủi ro crash, giấy phép)

---

## ♻️ Đã có sẵn (bỏ khỏi danh sách)
- 📌 Ghim mục Clipboard · 🧹 Bỏ qua nội dung nhạy cảm trong Clipboard
- 📚 Quản lý từ đã học (xem, tìm, xóa từng từ)
- 🔍 Popup phóng to phím và ký tự thay thế khi giữ phím
- 🔢 Bàn phím số 3×4 tự bật cho ô số, điện thoại, thập phân
- ✍️ Bỏ dấu cuối từ và kiểu mới/cũ (`hoà, thuý` / `hòa, thúy`)
- 🖱️ Chế độ con trỏ ngang khi giữ phím cách · ⏎ Nhấn đúp phím cách ra dấu chấm · 🔡 Tự viết hoa đầu câu
- ⌫ Giữ phím xóa: xóa từng ký tự, sau khoảng 2 giây thì xóa từng từ

---

## 📐 Ghi chú thiết kế
- **D77:** hàng phím dưới giống nhau ở mọi ô nhập. Dấu `.` cạnh phím cách từng bị bỏ vì chạm nhầm khi gõ địa chỉ web, nên phím cạnh dấu cách luôn **mặc định là chuyển bàn phím**.
- Nguồn ý tưởng: Gemini, HeliBoard, FlorisBoard, FUTO Keyboard, Laban Key, Gboard, SwiftKey, và ý của chính anh Tuấn.
