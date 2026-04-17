# Architectural & Enterprise Patterns

## Giới thiệu

Đây là các pattern được sử dụng rộng rãi trong kiến trúc hệ thống thực tế, đặc biệt trong microservices, hệ thống phân tán và bảo mật.

## Danh sách Patterns

### Distributed System Patterns (Hệ thống phân tán)
| Pattern | Mô tả |
|---------|--------|
| [Saga](saga/) | Quản lý transaction phân tán qua chuỗi các bước có thể bù trừ (compensate) |
| [Circuit Breaker](circuit_breaker/) | Ngắt mạch khi service lỗi liên tục, tránh cascading failure |
| [Event Sourcing](event_sourcing/) | Lưu trữ mọi thay đổi dưới dạng event thay vì chỉ lưu trạng thái cuối |
| [CQRS](cqrs/) | Tách biệt model đọc và ghi để tối ưu hiệu năng |
| [Retry](retry/) | Tự động thử lại khi gặp lỗi tạm thời |

### Security Patterns (Bảo mật)
| Pattern | Mô tả |
|---------|--------|
| [Authentication - JWT](authentication/) | Xác thực người dùng bằng JWT Token |
| [Authorization - RBAC](authorization/) | Phân quyền dựa trên vai trò (Role-Based Access Control) |
| [Rate Limiter](rate_limiter/) | Giới hạn số request để chống DDoS/brute force |

### API Patterns
| Pattern | Mô tả |
|---------|--------|
| [API Gateway](api_gateway/) | Điểm vào duy nhất cho tất cả request đến microservices |
| [Service Registry](service_registry/) | Đăng ký và khám phá service trong hệ thống phân tán |
