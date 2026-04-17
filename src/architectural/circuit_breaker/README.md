# Circuit Breaker Pattern

## Định nghĩa
Circuit Breaker ngăn ứng dụng liên tục gọi đến service đang lỗi. Giống như **cầu dao điện** - khi phát hiện quá tải, tự động ngắt mạch để bảo vệ hệ thống.

## Vấn đề giải quyết
Khi một service bị lỗi, nếu tiếp tục gọi sẽ:
- Tốn tài nguyên (thread, connection) chờ timeout
- Gây cascading failure (lỗi lan truyền sang các service khác)
- Trải nghiệm người dùng tệ (chờ lâu rồi lỗi)

## Ba trạng thái

```
         Thành công
    ┌──────────────────┐
    │                  │
    ▼                  │
┌────────┐  Lỗi vượt  ┌────────┐  Hết thời gian  ┌───────────┐
│ CLOSED │ ──ngưỡng──► │  OPEN  │ ───chờ────────► │ HALF_OPEN │
│(Bình   │             │(Ngắt   │                  │(Thử lại)  │
│thường) │             │ mạch)  │  ◄───Lỗi lại──  │           │
└────────┘             └────────┘                  └─────┬─────┘
    ▲                                                    │
    │                    Thành công                      │
    └────────────────────────────────────────────────────┘
```

- **CLOSED**: Hoạt động bình thường, đếm số lỗi
- **OPEN**: Ngắt mạch, từ chối mọi request ngay lập tức (fail fast)
- **HALF_OPEN**: Cho phép một số request thử lại, nếu OK → CLOSED, nếu lỗi → OPEN

## Ví dụ thực tế
**Gọi API bên thứ ba** - Khi payment gateway bị sập, Circuit Breaker ngắt mạch ngay thay vì để hàng nghìn request chờ timeout.

## Ưu điểm
- Fail fast: trả lỗi ngay thay vì chờ timeout
- Ngăn cascading failure
- Tự phục hồi khi service hoạt động lại

## Nhược điểm
- Cần tinh chỉnh ngưỡng (threshold) phù hợp
- Phức tạp hơn khi kết hợp với retry
