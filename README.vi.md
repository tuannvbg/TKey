# TKey

🇻🇳 **Tiếng Việt** · [🇬🇧 English](README.md) · [🇨🇳 中文](README.zh.md) · [🇷🇺 Русский](README.ru.md)

**TKey** là bộ gõ tiếng Việt cho Android, một bản mod **không chính thức** của [Vikey](https://vikey.app) do Tuấn Nguyễn ([@tuannvbg](https://github.com/tuannvbg)) thực hiện. TKey ra đời để thêm những tính năng hằng ngày mà Vikey chưa có, mà vẫn giữ nguyên bộ máy gõ nhanh và nhẹ của Vikey.

## 🤝 TKey và Vikey

- **Vikey** do Tony Dinh thiết kế và phát triển, dựa trên dự án mã nguồn mở **OpenKey** của Tuyen Mai.
- **TKey** là bản mod của Tuấn Nguyễn trên nền Vikey. Mọi tính năng mới dưới đây là do TKey bổ sung, **không phải của Tony Dinh** hay Vikey gốc.
- TKey không liên kết với tác giả Vikey và không thay thế Vikey. Hai ứng dụng cài được song song (TKey dùng mã ứng dụng riêng `io.github.tuannvbg.tkey`).
- Nếu bạn muốn bản chính thức, hãy dùng Vikey tại [vikey.app](https://vikey.app).

## 💡 Vì sao có TKey

Mình dùng Vikey hằng ngày và muốn có thêm vài thứ ngay trên bàn phím: lưu ghi chú nhanh, xem lại những gì vừa sao chép, gõ tắt các cụm hay dùng và gợi ý emoji. TKey được làm để giải quyết đúng những nhu cầu đó.

## 🤖 Làm bằng vibe-coding

TKey được làm bằng vibe-coding: một người từng làm lập trình viên nhưng chưa quen Kotlin mô tả ý tưởng và logic, thử trên máy thật, tự gỡ lỗi, còn [Perplexity AI](https://www.perplexity.ai) viết code, trên nền Vikey của Tony Dinh. Mình khuyến khích mọi người thử vibe-coding, vì nó cho thấy AI ngày càng hoàn thiện, nhưng người làm vẫn cần thử và chịu trách nhiệm về kết quả.

## ✨ Tính năng thêm vào

| Tính năng | Mô tả |
|---|---|
| 😀 Gợi ý emoji | Gợi ý emoji ngay trên dải gợi ý khi gõ từ (ví dụ "mưa" ra 🌧, "xe hơi" ra 🚗); chạm để chèn sau chữ, hoặc bật "Thay chữ bằng emoji" để thay luôn chữ |
| 📝 Ghi chú | Lưu, ghim, tìm kiếm, sắp xếp, nhập nhiều ghi chú liên tiếp, cảnh báo khi thoát chưa lưu |
| 📋 Bảng nhớ tạm | Lịch sử những gì đã sao chép để chèn lại; nội dung nhạy cảm (mật khẩu) được bỏ qua |
| ⚡ Gõ tắt | Gõ viết tắt rồi bấm cách để thay bằng cụm đầy đủ (ví dụ `vn` thành "Việt Nam"); có ghim, tìm kiếm, sắp xếp, xóa có xác nhận |
| 💾 Xuất và nhập | Sao lưu ghi chú và gõ tắt ra file JSON; chọn chung một file hoặc riêng từng loại; nhập gộp và bỏ mục trùng |
| ⚙️ Nút cài đặt | Mở nhanh cài đặt TKey ngay từ bàn phím |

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

1. **Nên quét ứng dụng:** Play Protect đề nghị gửi file APK cho Google quét bảo mật. Bấm **Quét ứng dụng**.
2. **Ứng dụng này có vẻ an toàn:** sau khi quét xong, bấm **Cài đặt**.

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
- TKey, mod không chính thức bởi Tuấn Nguyễn (@tuannvbg), làm bằng vibe-coding cùng Perplexity AI.
- Mã nguồn theo giấy phép **GPL-3.0**; bản mod này cũng phát hành theo GPL-3.0. Xem file `LICENSE`.

## 🔐 Chữ ký chính thức / Official signature

Mọi bản APK TKey phát hành trên GitHub Releases đều được ký bằng cùng một khóa.
All TKey APKs published on GitHub Releases are signed with the same key.

SHA-256: `60:EF:A6:9B:33:24:9F:DD:69:11:46:2B:F9:50:E9:AD:5B:92:EE:46:5E:91:65:A6:0B:6F:58:33:92:78:7E:A2`
