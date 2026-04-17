# Strategy Pattern

## Định nghĩa
Strategy định nghĩa **họ thuật toán**, đóng gói từng thuật toán và cho phép **hoán đổi** chúng tại runtime. Client có thể chọn thuật toán phù hợp mà không cần sửa code.

## Khi nào sử dụng?
- Khi có nhiều thuật toán cho cùng một tác vụ và muốn chọn tại runtime
- Khi muốn tránh câu lệnh if-else/switch dài
- Khi muốn dễ dàng thêm thuật toán mới

## Ví dụ thực tế
**Tính phí vận chuyển** - Ứng dụng e-commerce hỗ trợ nhiều hình thức vận chuyển (tiêu chuẩn, nhanh, hỏa tốc), mỗi loại có công thức tính phí khác nhau.

## Ưu điểm
- Hoán đổi thuật toán tại runtime
- Tuân thủ Open/Closed Principle
- Loại bỏ if-else/switch phức tạp
- Dễ test từng strategy riêng biệt

## Nhược điểm
- Client phải biết các strategy có sẵn để chọn
- Tăng số lượng class
