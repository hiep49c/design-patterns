# CQRS Pattern (Command Query Responsibility Segregation)

## Định nghĩa
CQRS **tách biệt model đọc (Query) và model ghi (Command)**. Thay vì dùng chung một model cho cả đọc và ghi, mỗi bên có model riêng được tối ưu cho mục đích của nó.

## Vấn đề giải quyết
- Model dùng chung cho đọc/ghi thường là sự thỏa hiệp, không tối ưu cho bên nào
- Đọc thường cần dữ liệu đã được tổng hợp (denormalized), ghi cần dữ liệu chuẩn hóa (normalized)
- Tải đọc và ghi có thể rất khác nhau (đọc nhiều hơn ghi)

## Ví dụ thực tế
**Hệ thống quản lý sản phẩm:**
- **Command (Ghi)**: Thêm/sửa/xóa sản phẩm → model chuẩn hóa, có validation
- **Query (Đọc)**: Hiển thị danh sách, tìm kiếm → model denormalized, tối ưu tốc độ

## Ưu điểm
- Tối ưu riêng cho đọc và ghi
- Scale độc lập (đọc nhiều → scale read model)
- Kết hợp tốt với Event Sourcing

## Nhược điểm
- Phức tạp hơn CRUD đơn giản
- Dữ liệu có thể tạm thời không đồng bộ (eventual consistency)
