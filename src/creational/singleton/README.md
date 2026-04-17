# Singleton Pattern

## Định nghĩa
Singleton đảm bảo rằng một class chỉ có **duy nhất một instance** (thể hiện) trong toàn bộ ứng dụng, và cung cấp một điểm truy cập toàn cục đến instance đó.

## Khi nào sử dụng?
- Khi cần đúng một đối tượng duy nhất trong toàn hệ thống (ví dụ: quản lý kết nối database, cấu hình ứng dụng, logging)
- Khi muốn kiểm soát chặt chẽ việc truy cập đến tài nguyên dùng chung

## Ví dụ thực tế
**Quản lý kết nối Database** - Trong ứng dụng thực tế, bạn không muốn tạo nhiều connection pool. Singleton đảm bảo chỉ có một pool duy nhất được chia sẻ.

## Sơ đồ

```
┌─────────────────────────────┐
│      DatabaseConnection     │
├─────────────────────────────┤
│ - instance: DatabaseConnection (static) │
│ - url: String               │
│ - connectionCount: int      │
├─────────────────────────────┤
│ - DatabaseConnection()      │  ← Constructor private
│ + getInstance(): DatabaseConnection (static) │
│ + connect(): void           │
│ + getConnectionCount(): int │
└─────────────────────────────┘
```

## Các cách triển khai

### 1. Eager Initialization (Khởi tạo sớm)
Instance được tạo ngay khi class được load. Đơn giản nhưng tốn tài nguyên nếu instance không được dùng.

### 2. Lazy Initialization + Double-Checked Locking (Khởi tạo lười - Thread-safe)
Instance chỉ được tạo khi cần. Dùng `synchronized` và `volatile` để đảm bảo an toàn trong môi trường đa luồng.

### 3. Enum Singleton (Khuyến nghị bởi Joshua Bloch)
Cách đơn giản và an toàn nhất, tự động xử lý serialization và thread-safety.

## Ưu điểm
- Đảm bảo chỉ có một instance duy nhất
- Cung cấp điểm truy cập toàn cục
- Instance chỉ được tạo khi cần (lazy initialization)

## Nhược điểm
- Vi phạm Single Responsibility Principle (vừa quản lý logic vừa quản lý vòng đời)
- Khó test do trạng thái toàn cục
- Có thể gây vấn đề trong môi trường đa luồng nếu không cẩn thận
