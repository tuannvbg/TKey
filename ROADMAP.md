# 🗺️ TKey Roadmap & Ideas

Cập nhật: 23/12/2026 · Bản mới nhất đã phát hành: **1.0.38** · Đang làm: **1.0.39**

Mỗi tính năng người dùng nhìn thấy được phải kèm: chuỗi giao diện đủ **15 ngôn ngữ**, một dòng ghi chú bản dựng (`bn_...`, cuối màn About), mục trong README/Pages và ảnh minh họa nếu cần.

---

## ✅ Đã phát hành · 1.0.38
- 🌐 15 ngôn ngữ giao diện (thêm Hindi, Tamil, Belarus để tri ân các nhà sáng lập Perplexity AI)
- 🗣️ Bàn phím, ghi chú, bảng emoji và lời mời đánh giá theo ngôn ngữ đã chọn
- 📜 Ghi chú bản dựng và ghi công trong About, dịch đủ 15 ngôn ngữ
- 🚫 Ứng dụng tắt TKey (gõ thường)
- 💡 Dải gợi ý gọn hơn, nút trợ giúp (?) luôn hiện

---

## 🚧 1.0.39 · Đang làm
- [x] ⌨️ **Phím cạnh dấu cách** tùy chọn trong Cài đặt: chuyển bàn phím (mặc định) / dấu chấm `.` / cài đặt TKey / ghi chú. Code xong, đã thử trên máy, chờ phát hành.
- [ ] 🧩 **Gõ tắt động**: `{date}`, `{time}`, `{clip}` trong nội dung gõ tắt
- [ ] ↕️ **Trackpad dọc**: trong chế độ con trỏ (giữ phím cách) trượt lên xuống để đổi dòng. Chế độ ngang đã có.
- [ ] 🕶️ **Tab ẩn danh**: tôn trọng cờ `IME_FLAG_NO_PERSONALIZED_LEARNING` của trình duyệt (dừng học từ, dừng lưu clipboard)
- [ ] 🔒 Ghi **"không có quyền Internet"** vào README và Pages (manifest hiện chỉ khai `VIBRATE`)
- [ ] 💾 Cân nhắc `allowBackup="false"` để lời hứa "dữ liệu ở lại trên máy" chặt hơn

---

## 📋 1.0.40
- [ ] 🧮 Máy tính nhẩm trên dải gợi ý (gõ `150000*3+25000=`)
- [ ] 🛠️ Thanh phím cho lập trình viên (`Tab`, `{ }`, `[ ]`, `\`, `|`, `~`…), hợp với Termux
- [ ] 🧭 Bảng điều hướng con trỏ: mũi tên, chọn tất cả, sao chép, cắt, dán, Home/End
- [ ] 🔠 Đổi hoa/thường khi bôi đen
- [ ] 🅰️ Bỏ dấu tiếng Việt một chạm
- [ ] 🕹️ Thanh trượt độ trễ nhấn giữ và khoảng đệm đáy ("Cảm giác gõ")
- [ ] 🔢 Nút chuyển numpad 3×4 từ trang số
- [ ] 📱 Khóa ngôn ngữ theo từng ứng dụng (mở rộng danh sách tắt TKey)

---

## 🗓️ 1.1.x
- [ ] 🗑️ Vuốt phím xóa theo từ + Hoàn tác
- [ ] 🗂️ Tự động sao lưu JSON (cần chọn thư mục một lần qua SAF, không ghi thẳng vào `Documents`)
- [ ] 🔑 Chip dán nhanh OTP/link (thiết kế riêng để không lộ nội dung nhạy cảm)
- [ ] ✂️ Tách số, link, mã đơn từ tin nhắn dài trong Clipboard
- [ ] ⏳ Tự xóa clipboard chưa ghim theo giờ
- [ ] 🛡️ Danh sách từ ngoại lệ không bỏ dấu
- [ ] 🖼️ Ảnh nền bàn phím (chỉnh mờ, tối) · 🎨 Màu theo hình nền (Android 12+)
- [ ] 👓 Chế độ chữ to, tương phản cao
- [ ] 📊 Thống kê gõ cục bộ · ♻️ Đặt lại từng phần
- [ ] 🧱 Sắp xếp nút trên thanh công cụ · 🔣 Ký tự phụ nhấn giữ mở rộng

---

## 🔭 1.2.x trở đi / cần cân nhắc
- 🤚 Chế độ một tay (phải tính lại kích thước toàn bộ bàn phím và bảng emoji)
- ⌨️ Kiểu gõ **VNI** (phải thêm vào lõi bộ gõ, đụng các bài kiểm tra Engine rules)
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
