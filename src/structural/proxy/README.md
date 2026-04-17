# Proxy Pattern

## Định nghĩa
Proxy cung cấp một **đối tượng đại diện** để kiểm soát truy cập đến đối tượng khác. Proxy có cùng interface với đối tượng gốc nên client không phân biệt được.

## Khi nào sử dụng?
- **Protection Proxy**: Kiểm soát quyền truy cập (phân quyền)
- **Virtual Proxy**: Trì hoãn khởi tạo đối tượng nặng (lazy loading)
- **Caching Proxy**: Cache kết quả để tránh tính toán lại
- **Logging Proxy**: Ghi log truy cập

## Ví dụ thực tế
**Kiểm soát quyền truy cập tài liệu** - Trong hệ thống quản lý tài liệu, không phải ai cũng được xem mọi tài liệu. Proxy kiểm tra quyền trước khi cho phép truy cập.

## Ưu điểm
- Kiểm soát truy cập mà client không biết
- Có thể quản lý vòng đời đối tượng
- Hoạt động ngay cả khi đối tượng gốc chưa sẵn sàng

## Nhược điểm
- Tăng thời gian phản hồi do thêm lớp trung gian
- Code phức tạp hơn
