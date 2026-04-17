# Retry Pattern

## Định nghĩa
Retry tự động **thử lại** một thao tác khi gặp lỗi tạm thời (transient error), với chiến lược chờ giữa các lần thử (backoff strategy).

## Vấn đề giải quyết
Trong hệ thống phân tán, lỗi tạm thời rất phổ biến: network timeout, service quá tải, database lock... Nhiều lỗi sẽ tự hết nếu thử lại sau vài giây.

## Các chiến lược Backoff
- **Fixed Delay**: Chờ cố định (ví dụ: 1 giây mỗi lần)
- **Exponential Backoff**: Tăng dần thời gian chờ (1s, 2s, 4s, 8s...)
- **Exponential + Jitter**: Thêm yếu tố ngẫu nhiên để tránh thundering herd

## Ưu điểm
- Xử lý lỗi tạm thời tự động
- Tăng độ tin cậy của hệ thống
- Cấu hình linh hoạt (số lần thử, thời gian chờ)

## Nhược điểm
- Không phù hợp cho lỗi vĩnh viễn (sẽ lãng phí thời gian thử lại)
- Cần kết hợp với Circuit Breaker để tránh retry vô hạn
