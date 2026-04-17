# Template Method Pattern

## Định nghĩa
Template Method định nghĩa **khung thuật toán** trong một method, để **subclass định nghĩa các bước cụ thể** mà không thay đổi cấu trúc tổng thể.

## Khi nào sử dụng?
- Khi nhiều class có thuật toán tương tự nhau, chỉ khác ở một số bước
- Khi muốn kiểm soát thứ tự các bước trong thuật toán
- Khi muốn cho phép subclass tùy chỉnh một số bước mà không thay đổi cấu trúc

## Ví dụ thực tế
**Quy trình tạo báo cáo** - Mọi báo cáo đều có quy trình: thu thập dữ liệu → xử lý → format → xuất file. Nhưng mỗi loại báo cáo (PDF, Excel, HTML) có cách format và xuất file khác nhau.

## Ưu điểm
- Tái sử dụng code chung trong base class
- Kiểm soát thứ tự thực hiện
- Subclass chỉ cần override các bước cần thiết

## Nhược điểm
- Subclass bị ràng buộc bởi khung thuật toán
- Khó bảo trì nếu template method có quá nhiều bước
