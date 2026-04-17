# Builder Pattern

## Định nghĩa
Builder tách việc **xây dựng một đối tượng phức tạp** khỏi biểu diễn của nó, cho phép cùng một quy trình xây dựng có thể tạo ra các biểu diễn khác nhau.

## Khi nào sử dụng?
- Khi đối tượng có nhiều thuộc tính, một số bắt buộc, một số tùy chọn
- Khi constructor có quá nhiều tham số (telescoping constructor anti-pattern)
- Khi muốn tạo các biến thể khác nhau của cùng một đối tượng

## Ví dụ thực tế
**Tạo đơn hàng (Order)** - Một đơn hàng có nhiều thông tin: sản phẩm, địa chỉ, phương thức thanh toán, mã giảm giá, ghi chú... Không phải tất cả đều bắt buộc.

## Sơ đồ

```
┌─────────────────────────────┐
│           Order             │  (Product - đối tượng phức tạp)
├─────────────────────────────┤
│ - customerName: String      │
│ - items: List<String>       │
│ - shippingAddress: String   │
│ - paymentMethod: String     │
│ - discountCode: String      │
│ - note: String              │
│ - giftWrap: boolean         │
├─────────────────────────────┤
│ + toString(): String        │
└──────────────┬──────────────┘
               │ chứa
┌──────────────┴──────────────┐
│        Order.Builder        │  (Builder - bên trong Order)
├─────────────────────────────┤
│ + customerName(name)        │  ← Bắt buộc
│ + addItem(item)             │  ← Bắt buộc (ít nhất 1)
│ + shippingAddress(addr)     │  ← Tùy chọn
│ + paymentMethod(method)     │  ← Tùy chọn
│ + discountCode(code)        │  ← Tùy chọn
│ + note(note)                │  ← Tùy chọn
│ + giftWrap(wrap)            │  ← Tùy chọn
│ + build(): Order            │  ← Tạo đối tượng cuối cùng
└─────────────────────────────┘
```

## Ưu điểm
- Code dễ đọc hơn nhờ method chaining (fluent API)
- Tách biệt logic xây dựng và biểu diễn
- Kiểm soát được quá trình tạo đối tượng (validate trước khi build)
- Đối tượng có thể immutable sau khi tạo

## Nhược điểm
- Code dài hơn so với constructor đơn giản
- Cần tạo thêm class Builder
