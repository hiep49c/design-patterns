# Abstract Factory Pattern

## Định nghĩa
Abstract Factory cung cấp một interface để tạo **các họ đối tượng liên quan** mà không cần chỉ rõ class cụ thể. Nó giống như "nhà máy của các nhà máy".

## Khi nào sử dụng?
- Khi hệ thống cần làm việc với nhiều họ sản phẩm liên quan
- Khi muốn đảm bảo các sản phẩm trong cùng một họ được dùng cùng nhau
- Khi muốn cung cấp thư viện sản phẩm mà chỉ lộ interface, không lộ implementation

## Ví dụ thực tế
**Giao diện đa nền tảng (UI Theme)** - Ứng dụng cần hỗ trợ giao diện Light và Dark. Mỗi theme có bộ Button, TextField, Checkbox riêng. Abstract Factory đảm bảo khi chọn Dark theme thì TẤT CẢ component đều là Dark.

## Sơ đồ

```
┌──────────────┐     ┌──────────────┐     ┌──────────────┐
│   Button     │     │  TextField   │     │  Checkbox    │  (Abstract Products)
└──────┬───────┘     └──────┬───────┘     └──────┬───────┘
       │                    │                    │
  ┌────┴────┐          ┌────┴────┐          ┌────┴────┐
  │Light│Dark│          │Light│Dark│          │Light│Dark│  (Concrete Products)
  └─────┴───┘          └─────┴───┘          └─────┴───┘

┌─────────────────────────┐
│      UIFactory          │  (Abstract Factory)
│─────────────────────────│
│ + createButton()        │
│ + createTextField()     │
│ + createCheckbox()      │
└────────────┬────────────┘
        ┌────┴────┐
        │         │
┌───────┴──┐  ┌───┴────────┐
│LightTheme│  │DarkTheme   │  (Concrete Factories)
│Factory   │  │Factory     │
└──────────┘  └────────────┘
```

## Ưu điểm
- Đảm bảo tính nhất quán giữa các sản phẩm cùng họ
- Tuân thủ Open/Closed Principle
- Dễ dàng thay đổi toàn bộ họ sản phẩm chỉ bằng cách đổi factory

## Nhược điểm
- Thêm sản phẩm mới vào họ đòi hỏi sửa tất cả factory (vi phạm OCP ở chiều này)
- Code phức tạp với nhiều interface và class
