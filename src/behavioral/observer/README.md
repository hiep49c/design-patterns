# Observer Pattern

## Định nghĩa
Observer định nghĩa quan hệ **một-nhiều** giữa các đối tượng. Khi một đối tượng (Subject) thay đổi trạng thái, tất cả đối tượng phụ thuộc (Observers) sẽ được **tự động thông báo** và cập nhật.

## Khi nào sử dụng?
- Khi thay đổi ở một đối tượng cần thông báo cho nhiều đối tượng khác
- Khi không biết trước có bao nhiêu đối tượng cần thông báo
- Khi muốn giảm coupling giữa subject và observers

## Ví dụ thực tế
**Hệ thống thông báo giá cổ phiếu** - Khi giá cổ phiếu thay đổi, tất cả nhà đầu tư đã đăng ký theo dõi sẽ nhận được thông báo tự động.

## Sơ đồ

```
┌──────────────────┐         ┌──────────────────┐
│   StockExchange  │ 1 ──► * │    Investor      │
│   (Subject)      │         │   (Observer)      │
│──────────────────│         │──────────────────│
│ + subscribe()    │         │ + update(stock,   │
│ + unsubscribe()  │         │         price)    │
│ + setPrice()     │         └──────────────────┘
│ + notifyAll()    │
└──────────────────┘
```

## Ưu điểm
- Loose coupling giữa Subject và Observer
- Thêm/bớt observer tại runtime
- Tuân thủ Open/Closed Principle

## Nhược điểm
- Observer được thông báo theo thứ tự ngẫu nhiên
- Có thể gây memory leak nếu quên unsubscribe
