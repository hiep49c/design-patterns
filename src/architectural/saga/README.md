# Saga Pattern

## Định nghĩa
Saga quản lý **transaction phân tán** bằng cách chia thành chuỗi các transaction nhỏ (local transaction). Mỗi bước có một **compensating transaction** (giao dịch bù trừ) để rollback nếu bước sau thất bại.

## Vấn đề giải quyết
Trong microservices, một nghiệp vụ có thể liên quan đến nhiều service (Order, Payment, Inventory, Shipping). Không thể dùng database transaction truyền thống vì mỗi service có database riêng.

## Hai cách triển khai

### 1. Choreography (Biên đạo)
- Mỗi service tự lắng nghe event và quyết định bước tiếp theo
- Không có bộ điều phối trung tâm
- Phù hợp: ít bước, logic đơn giản

### 2. Orchestration (Điều phối) ← Ví dụ này
- Có một **Saga Orchestrator** điều phối toàn bộ quy trình
- Orchestrator gọi từng service theo thứ tự
- Nếu bước nào thất bại → gọi compensate ngược lại
- Phù hợp: nhiều bước, logic phức tạp

## Ví dụ thực tế
**Đặt hàng e-commerce:**
```
Bước 1: Tạo đơn hàng (Order Service)
Bước 2: Trừ tiền (Payment Service)
Bước 3: Trừ tồn kho (Inventory Service)
Bước 4: Tạo đơn vận chuyển (Shipping Service)

Nếu Bước 3 thất bại:
  → Compensate Bước 2: Hoàn tiền
  → Compensate Bước 1: Hủy đơn hàng
```

## Sơ đồ

```
                    Saga Orchestrator
                          │
          ┌───────────────┼───────────────┐
          │               │               │
     ┌────▼────┐    ┌─────▼─────┐   ┌─────▼─────┐
     │ Order   │    │ Payment   │   │ Inventory │
     │ Service │    │ Service   │   │ Service   │
     └────┬────┘    └─────┬─────┘   └─────┬─────┘
          │               │               │
     createOrder()   charge()        reserveStock()
     cancelOrder()   refund()        releaseStock()
     (compensate)    (compensate)    (compensate)
```

## Ưu điểm
- Quản lý transaction phân tán mà không cần 2PC (Two-Phase Commit)
- Mỗi service giữ tính độc lập
- Có thể rollback từng bước

## Nhược điểm
- Phức tạp khi có nhiều bước
- Khó debug khi lỗi xảy ra giữa chừng
- Dữ liệu có thể tạm thời không nhất quán (eventual consistency)
