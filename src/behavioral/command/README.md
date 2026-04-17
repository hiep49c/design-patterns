# Command Pattern

## Định nghĩa
Command đóng gói một **yêu cầu thành đối tượng**, cho phép tham số hóa client với các yêu cầu khác nhau, xếp hàng đợi, ghi log, và hỗ trợ **undo/redo**.

## Khi nào sử dụng?
- Khi cần hỗ trợ undo/redo
- Khi muốn xếp hàng đợi các thao tác
- Khi muốn ghi log các thao tác để phục hồi
- Khi muốn tách biệt đối tượng gửi yêu cầu và đối tượng thực hiện

## Ví dụ thực tế
**Text Editor với Undo/Redo** - Mỗi thao tác (gõ chữ, xóa, in đậm...) được đóng gói thành Command. Có thể undo từng bước và redo lại.

## Ưu điểm
- Hỗ trợ undo/redo dễ dàng
- Tách biệt invoker và receiver
- Dễ thêm command mới (Open/Closed Principle)

## Nhược điểm
- Tăng số lượng class
- Code phức tạp hơn cho các thao tác đơn giản
