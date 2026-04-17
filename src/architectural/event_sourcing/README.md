# Event Sourcing Pattern

## Định nghĩa
Thay vì chỉ lưu **trạng thái hiện tại** của đối tượng, Event Sourcing lưu **tất cả các sự kiện (event)** đã xảy ra. Trạng thái hiện tại được tái tạo bằng cách replay toàn bộ event.

## Vấn đề giải quyết
- Mất lịch sử thay đổi khi chỉ lưu trạng thái cuối
- Không thể audit (kiểm toán) ai đã làm gì, khi nào
- Không thể quay lại trạng thái tại một thời điểm trong quá khứ

## Ví dụ thực tế
**Tài khoản ngân hàng** - Thay vì chỉ lưu số dư hiện tại, lưu mọi giao dịch (nạp tiền, rút tiền, chuyển khoản). Số dư = replay tất cả giao dịch từ đầu.

## Ưu điểm
- Lịch sử đầy đủ, có thể audit
- Có thể tái tạo trạng thái tại bất kỳ thời điểm nào
- Hỗ trợ debug và phân tích

## Nhược điểm
- Phức tạp hơn CRUD truyền thống
- Event store có thể rất lớn theo thời gian
- Cần snapshot để tối ưu hiệu năng
