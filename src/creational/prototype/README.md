# Prototype Pattern

## Định nghĩa
Prototype cho phép tạo đối tượng mới bằng cách **sao chép (clone)** một đối tượng hiện có, thay vì tạo mới từ đầu.

## Khi nào sử dụng?
- Khi việc tạo đối tượng tốn nhiều tài nguyên (đọc DB, gọi API, tính toán phức tạp)
- Khi muốn tạo bản sao độc lập của đối tượng để chỉnh sửa mà không ảnh hưởng bản gốc
- Khi hệ thống cần tạo nhiều đối tượng tương tự nhau

## Ví dụ thực tế
**Template tài liệu** - Trong hệ thống quản lý tài liệu, thay vì tạo mới từ đầu, người dùng clone một template có sẵn rồi chỉnh sửa theo nhu cầu.

## Ưu điểm
- Tạo đối tượng nhanh hơn khi khởi tạo tốn kém
- Giảm số lượng subclass
- Linh hoạt trong việc tạo đối tượng phức tạp

## Nhược điểm
- Clone đối tượng có tham chiếu vòng (circular reference) rất phức tạp
- Cần phân biệt shallow copy và deep copy
