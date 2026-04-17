# Composite Pattern

## Định nghĩa
Composite tổ chức đối tượng theo **cấu trúc cây** để biểu diễn quan hệ phần-toàn thể. Client có thể xử lý đối tượng đơn lẻ và nhóm đối tượng theo cùng một cách.

## Khi nào sử dụng?
- Khi cần biểu diễn cấu trúc cây (phân cấp)
- Khi muốn client xử lý đối tượng đơn và nhóm đối tượng giống nhau
- Ví dụ: hệ thống file (file/folder), menu (item/submenu), tổ chức (nhân viên/phòng ban)

## Ví dụ thực tế
**Cơ cấu tổ chức công ty** - Công ty có các phòng ban, mỗi phòng ban có nhân viên và có thể có phòng ban con. Composite cho phép tính tổng lương của bất kỳ cấp nào.

## Ưu điểm
- Dễ thêm loại component mới
- Client code đơn giản (không cần phân biệt leaf và composite)

## Nhược điểm
- Khó hạn chế loại component trong composite
