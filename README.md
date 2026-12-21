# TKey

**TKey** là bộ gõ tiếng Việt cho Android, một bản mod **không chính thức** của [Vikey](https://vikey.app) do Tuấn Nguyễn ([@tuannvbg](https://github.com/tuannvbg)) thực hiện. TKey ra đời để thêm những tính năng hằng ngày mà Vikey chưa có, mà vẫn giữ nguyên bộ máy gõ nhanh và nhẹ của Vikey.

> TKey is an unofficial mod of Vikey, a Vietnamese keyboard. It adds notes, clipboard history, text shortcuts and selectable export/import. Android first; other platforms later.

## TKey và Vikey

- **Vikey** do Tony Dinh thiết kế và phát triển, dựa trên dự án mã nguồn mở **OpenKey** của Tuyen Mai.
- **TKey** là bản mod của Tuấn Nguyễn trên nền Vikey. Mọi tính năng mới dưới đây là do TKey bổ sung, **không phải của Tony Dinh** hay Vikey gốc.
- TKey không liên kết với tác giả Vikey và không thay thế Vikey. Hai ứng dụng cài được song song (TKey dùng mã ứng dụng riêng `io.github.tuannvbg.tkey`).
- Nếu bạn muốn bản chính thức, hãy dùng Vikey tại [vikey.app](https://vikey.app).

## Vì sao có TKey

Mình dùng Vikey hằng ngày và muốn có thêm vài thứ ngay trên bàn phím: lưu ghi chú nhanh, xem lại những gì vừa sao chép, và gõ tắt các cụm hay dùng. TKey được làm để giải quyết đúng những nhu cầu đó, và là nơi mình thử nghiệm với sự hỗ trợ của [Perplexity AI](https://www.perplexity.ai).

## Tính năng thêm vào

| Tính năng | Mô tả |
|---|---|
| Ghi chú | Lưu, sắp xếp, nhập nhiều ghi chú liên tiếp, cảnh báo khi thoát chưa lưu |
| Bảng nhớ tạm | Lịch sử những gì đã sao chép để chèn lại; nội dung nhạy cảm (mật khẩu) được bỏ qua |
| Gõ tắt | Gõ viết tắt rồi bấm cách để thay bằng cụm đầy đủ (ví dụ `vn` thành "Việt Nam") |
| Xuất và nhập | Sao lưu ghi chú và gõ tắt ra file JSON; chọn chung một file hoặc riêng từng loại; nhập gộp và bỏ mục trùng |
| Nút cài đặt | Mở nhanh cài đặt TKey ngay từ bàn phím |

## Tự chuyển Anh/Việt

Công tắc **Tự chuyển Anh/Việt** trong cài đặt điều khiển toàn bộ việc tự đổi ngôn ngữ khi gõ:

- **Bật:** bàn phím tự chuyển sang tiếng Anh khi bạn gõ một từ tiếng Anh (ví dụ gõ `ww` rồi dấu cách), và chuyển lại khi cần. Mục **Tạm dừng 5 giây** giúp tạm ngưng việc này sau khi bạn tự đổi ngôn ngữ bằng tay.
- **Tắt:** bàn phím **không bao giờ** tự đổi ngôn ngữ. Mục Tạm dừng bị làm mờ vì không còn tác dụng. Khi đó, theo kiểu Telex chuẩn, `ww` ra một chữ "w" (gõ `www` để ra "ww").
- Mục **Tiếng Anh cho web, email** là cài đặt riêng: bật thì ô địa chỉ web và email luôn dùng tiếng Anh, bất kể công tắc tự chuyển.

## Nền tảng

- **Android:** đang được phát triển và thử nghiệm thực tế.
- **iOS và macOS:** thư mục tương ứng trong repo là mã kế thừa từ Vikey, **chưa được TKey chỉnh sửa hay kiểm thử**. Mình không có máy Mac hay Linux, nên sẽ thử trên iPhone của bạn bè khi có thể. Bạn nào có thiết bị và muốn giúp thì rất hoan nghênh.

## Tải và cài đặt

Hiện chưa có bản phát hành chính thức. Bản dựng thử lấy từ tab **Actions** của repo, workflow **android**, mục Artifacts (`TKey-APK`), bên trong là `TKey-release.apk`. Sau khi cài, vào Cài đặt của điện thoại, bật bàn phím TKey và chọn làm bàn phím đang dùng.

## Góp ý và báo lỗi

Mở [Issues](../../issues/new) trên GitHub (cần tài khoản GitHub). Hãy ghi rõ phiên bản (xem ở cuối màn hình cài đặt TKey) và các bước tái hiện.

## Ghi công và giấy phép

- Vikey, thiết kế và phát triển bởi Tony Dinh.
- OpenKey, bởi Tuyen Mai.
- TKey, mod không chính thức bởi Tuấn Nguyễn (@tuannvbg).
- Mã nguồn theo giấy phép **GPL-3.0**; bản mod này cũng phát hành theo GPL-3.0. Xem file `LICENSE`.

## Chữ ký chính thức / Official signature

Mọi bản APK TKey phát hành trên GitHub Releases đều được ký bằng cùng một khóa.
All TKey APKs published on GitHub Releases are signed with the same key.

SHA-256: `60:EF:A6:9B:33:24:9F:DD:69:11:46:2B:F9:50:E9:AD:5B:92:EE:46:5E:91:65:A6:0B:6F:58:33:92:78:7E:A2`
