# Quy trình làm việc TKey

## Kiểm tra trước khi push (đa ngữ)
Mọi gói vá có chuỗi mới phải chạy bước này ngay sau `patch_...py` và trước `tkey_push.sh`:

```
cd ~/Vikey && unzip -o /sdcard/Download/tkey-check-strings.zip && python3 check_strings.py
```

Phải ra `strings OK (<n> files)`. Nếu ra `FAIL:` thì sửa rồi chạy lại, không push.

`check_strings.py` bắt ba lỗi hay gặp, đều là lỗi đa ngữ:
- XML hỏng: dấu `&` trong chuỗi phải viết `&amp;`, `<` là `&lt;`, `>` là `&gt;`. Đây là lỗi đã làm hỏng build ở `strings_fest.xml` (tiếng Anh, Đức, Tamil).
- Trùng tên chuỗi trong cùng một file `strings*.xml`.
- Chuỗi dịch có `%s` hoặc `%d` khác bản tiếng Anh, gây crash lúc chạy chứ không phải lúc build.

Quy tắc khi viết chuỗi cho gói vá:
- Đủ 15 ngôn ngữ: `values`, `values-vi`, `values-be`, `values-cs`, `values-de`, `values-fr`, `values-hi`, `values-ja`, `values-km`, `values-ko`, `values-lo`, `values-ru`, `values-ta`, `values-uk`, `values-zh`.
- Sinh file XML bằng code có hàm thoát ký tự, không gõ tay.
- Trong Kotlin, chuỗi có `$` phải viết dấu gạch chéo ngược rồi `$`, dấu nháy kép phải có dấu gạch chéo ngược phía trước (script trong gói vá đã làm việc này).
- Bản xem thử trong màn lễ hội luôn dùng tiếng Anh để so sánh công bằng giữa các ngôn ngữ.

