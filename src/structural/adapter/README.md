# Adapter Pattern

## Định nghĩa
Adapter chuyển đổi **interface của một class thành interface mà client mong đợi**. Cho phép các class có interface không tương thích làm việc cùng nhau.

## Khi nào sử dụng?
- Khi muốn sử dụng class có sẵn nhưng interface không phù hợp
- Khi tích hợp thư viện bên thứ ba vào hệ thống hiện tại
- Khi cần chuyển đổi dữ liệu giữa các hệ thống khác nhau

## Ví dụ thực tế
**Tích hợp dịch vụ thanh toán bên thứ ba** - Hệ thống của bạn dùng interface `PaymentGateway`, nhưng dịch vụ bên thứ ba (Stripe, PayPal) có API hoàn toàn khác. Adapter giúp "dịch" giữa hai bên.

## Sơ đồ

```
Client code          Adapter                    Third-party service
     │                  │                              │
     │  pay(amount)     │                              │
     ├─────────────────►│  charge(cents, currency)     │
     │                  ├─────────────────────────────►│
     │                  │                              │
     │  ◄── result ─────│  ◄── response ───────────────│
```

## Ưu điểm
- Tuân thủ Single Responsibility Principle (tách logic chuyển đổi)
- Tuân thủ Open/Closed Principle (thêm adapter mới không sửa code cũ)
- Tái sử dụng code có sẵn mà không cần sửa đổi

## Nhược điểm
- Tăng độ phức tạp do thêm nhiều class/interface
- Đôi khi đơn giản hơn nếu sửa trực tiếp service class
