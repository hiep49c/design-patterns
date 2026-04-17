# Facade Pattern

## Định nghĩa
Facade cung cấp một **interface đơn giản** cho một hệ thống con phức tạp. Nó ẩn đi sự phức tạp bên trong và chỉ lộ ra những gì client cần.

## Khi nào sử dụng?
- Khi hệ thống con có nhiều class phức tạp mà client không cần biết chi tiết
- Khi muốn tạo lớp trung gian giữa client và hệ thống phức tạp
- Khi muốn giảm sự phụ thuộc giữa client và các class bên trong

## Ví dụ thực tế
**Đặt hàng online** - Khi khách hàng nhấn "Đặt hàng", hệ thống phải: kiểm tra tồn kho, xử lý thanh toán, tạo đơn vận chuyển, gửi email xác nhận. Facade gói tất cả vào một method đơn giản.

## Ưu điểm
- Đơn giản hóa interface cho client
- Giảm coupling giữa client và hệ thống con
- Không ngăn cản client truy cập trực tiếp hệ thống con khi cần

## Nhược điểm
- Facade có thể trở thành "God Object" nếu không cẩn thận
