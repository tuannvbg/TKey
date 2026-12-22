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

## Đang chờ làm trên Android

| Ý tưởng | Trạng thái | Ghi chú |
|---|---|---|
| Từ điển cá nhân tự học | ý tưởng | Nhớ từ và cả cụm nhiều từ ("TDP", "TP Bắc Ninh"). Học cục bộ, có quản lý và xóa, bỏ qua ô mật khẩu và ô nhạy cảm. Cần đọc `SuggestLM.kt` và `NextWords.kt` để chọn cách đưa vào dải gợi ý. |
| Thống kê kiểu Laban | ý tưởng | Mục riêng cuối Cài đặt. Chỉ lưu số liệu cục bộ, không lưu nội dung đã gõ. Công thức tiết kiệm phím chưa chốt. |
| Profiles | ý tưởng | Cục bộ trước; tách ghi chú, gõ tắt, thiết lập, từ học, thống kê; xuất nhập theo profile; có thể tự đổi theo app. Đăng nhập, đồng bộ Gmail để sau. Clipboard nhạy cảm cần xử lý cẩn thận. |
| Tự tạo theme riêng | ý tưởng | Sau khi theme có sẵn chạy ổn. |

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

-
