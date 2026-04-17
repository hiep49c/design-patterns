# Factory Method Pattern

## Định nghĩa
Factory Method định nghĩa một **interface để tạo đối tượng**, nhưng để **subclass quyết định** class nào sẽ được khởi tạo. Factory Method cho phép một class trì hoãn việc khởi tạo sang các subclass.

## Khi nào sử dụng?
- Khi không biết trước chính xác loại đối tượng nào cần tạo
- Khi muốn cung cấp cho người dùng thư viện cách mở rộng các thành phần bên trong
- Khi muốn tái sử dụng đối tượng hiện có thay vì tạo mới mỗi lần

## Ví dụ thực tế
**Hệ thống thanh toán** - Ứng dụng e-commerce cần hỗ trợ nhiều phương thức thanh toán (thẻ tín dụng, ví điện tử, chuyển khoản). Mỗi phương thức có logic xử lý khác nhau, nhưng quy trình chung là giống nhau.

## Sơ đồ

```
        ┌──────────────────┐
        │ PaymentProcessor │  (Abstract Creator)
        │──────────────────│
        │ + processPayment()│  ← Dùng factory method
        │ + createPayment() │  ← Factory Method (abstract)
        └────────┬─────────┘
                 │
        ┌────────┴─────────┐
        │                  │
┌───────┴────────┐  ┌──────┴─────────┐
│CreditCardProcessor│ │EWalletProcessor│  (Concrete Creators)
│────────────────│  │────────────────│
│+createPayment()│  │+createPayment()│
└───────┬────────┘  └──────┬─────────┘
        │                  │
        │ tạo ra           │ tạo ra
        ▼                  ▼
┌───────────────┐  ┌───────────────┐
│CreditCardPayment│ │EWalletPayment │  (Concrete Products)
└───────────────┘  └───────────────┘
        │                  │
        └────────┬─────────┘
                 │ implements
        ┌────────┴─────────┐
        │     Payment      │  (Product Interface)
        │──────────────────│
        │ + pay(amount)    │
        │ + refund(amount) │
        └──────────────────┘
```

## Ưu điểm
- Tuân thủ Open/Closed Principle: thêm loại thanh toán mới mà không sửa code cũ
- Tuân thủ Single Responsibility Principle: tách logic tạo đối tượng ra riêng
- Giảm sự phụ thuộc giữa creator và concrete product

## Nhược điểm
- Code phức tạp hơn do cần tạo nhiều subclass
- Mỗi loại product mới cần một creator tương ứng
