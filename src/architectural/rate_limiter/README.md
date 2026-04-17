# Rate Limiter Pattern

## Định nghĩa
Rate Limiter **giới hạn số lượng request** mà một client có thể gửi trong một khoảng thời gian. Bảo vệ hệ thống khỏi quá tải, DDoS, và brute force attack.

## Các thuật toán phổ biến

### 1. Fixed Window Counter
- Chia thời gian thành các cửa sổ cố định (ví dụ: mỗi phút)
- Đếm số request trong mỗi cửa sổ
- Đơn giản nhưng có vấn đề ở biên cửa sổ

### 2. Sliding Window Log
- Lưu timestamp của mỗi request
- Đếm request trong cửa sổ trượt
- Chính xác hơn nhưng tốn bộ nhớ

### 3. Token Bucket ← Ví dụ này
- Mỗi client có một "xô" chứa token
- Mỗi request tiêu tốn 1 token
- Token được bổ sung đều đặn theo thời gian
- Cho phép burst (gửi nhiều request cùng lúc nếu có đủ token)

### 4. Leaky Bucket
- Request được xử lý với tốc độ cố định
- Request thừa bị xếp hàng hoặc từ chối

## Ví dụ thực tế
**API Gateway** - Giới hạn mỗi user chỉ được gọi 10 request/giây. Nếu vượt quá → trả về HTTP 429 (Too Many Requests).

## Ưu điểm
- Bảo vệ hệ thống khỏi quá tải
- Chống DDoS và brute force
- Đảm bảo công bằng giữa các client

## Nhược điểm
- Cần đồng bộ trong hệ thống phân tán (dùng Redis)
- Có thể ảnh hưởng trải nghiệm user hợp lệ
