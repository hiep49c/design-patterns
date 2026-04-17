# Service Registry Pattern (Service Discovery)

## Định nghĩa
Service Registry là một **danh bạ trung tâm** nơi các microservice tự đăng ký địa chỉ của mình. Khi service A cần gọi service B, nó tra cứu Registry để tìm địa chỉ thay vì hardcode.

## Vấn đề giải quyết
Trong microservices, service có thể:
- Scale up/down (thêm/bớt instance)
- Thay đổi IP khi restart
- Deploy trên các host khác nhau

→ Không thể hardcode địa chỉ service!

## Hai mô hình

### 1. Client-Side Discovery ← Ví dụ này
- Client tự tra cứu Registry và chọn instance
- Client tự load balance
- Ví dụ: Netflix Eureka + Ribbon

### 2. Server-Side Discovery
- Client gửi request đến load balancer
- Load balancer tra cứu Registry và forward
- Ví dụ: AWS ALB, Kubernetes Service

## Sơ đồ

```
┌──────────────┐
│   Service    │  ← Danh bạ trung tâm
│   Registry   │
└──────┬───────┘
       │
  ┌────┼────────────────┐
  │    │                │
  │  register()      discover()
  │    │                │
┌─┴────┴──┐      ┌──────┴──────┐
│Service A│      │  Client /   │
│Service B│      │  Service C  │
│Service C│      └─────────────┘
└─────────┘
```

## Ưu điểm
- Tự động phát hiện service mới
- Hỗ trợ scale động
- Health check tự động loại bỏ service lỗi

## Nhược điểm
- Single point of failure (cần HA cho Registry)
- Tăng độ phức tạp hệ thống
- Network overhead cho heartbeat
