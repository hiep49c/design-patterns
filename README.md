# Design Patterns trong Java - Hướng dẫn thực hành

## Giới thiệu

Design Patterns (Mẫu thiết kế) là các giải pháp đã được kiểm chứng cho các vấn đề phổ biến trong thiết kế phần mềm. Chúng được chia thành 3 nhóm chính:

## 1. Creational Patterns (Mẫu khởi tạo)
Liên quan đến cách tạo đối tượng, giúp hệ thống độc lập với cách tạo, tổ hợp và biểu diễn đối tượng.

| Pattern | Mô tả |
|---------|--------|
| [Singleton](src/creational/singleton/) | Đảm bảo một class chỉ có duy nhất một instance |
| [Factory Method](src/creational/factory_method/) | Định nghĩa interface để tạo đối tượng, để subclass quyết định class nào được khởi tạo |
| [Abstract Factory](src/creational/abstract_factory/) | Tạo các họ đối tượng liên quan mà không cần chỉ rõ class cụ thể |
| [Builder](src/creational/builder/) | Tách việc xây dựng đối tượng phức tạp khỏi biểu diễn của nó |
| [Prototype](src/creational/prototype/) | Tạo đối tượng mới bằng cách sao chép đối tượng hiện có |

## 2. Structural Patterns (Mẫu cấu trúc)
Liên quan đến cách các class và đối tượng được kết hợp để tạo thành cấu trúc lớn hơn.

| Pattern | Mô tả |
|---------|--------|
| [Adapter](src/structural/adapter/) | Chuyển đổi interface của một class thành interface mà client mong đợi |
| [Decorator](src/structural/decorator/) | Thêm chức năng mới cho đối tượng một cách linh hoạt |
| [Facade](src/structural/facade/) | Cung cấp interface đơn giản cho một hệ thống con phức tạp |
| [Proxy](src/structural/proxy/) | Cung cấp đối tượng đại diện để kiểm soát truy cập đến đối tượng khác |
| [Composite](src/structural/composite/) | Tổ chức đối tượng theo cấu trúc cây để biểu diễn quan hệ phần-toàn thể |

## 3. Behavioral Patterns (Mẫu hành vi)
Liên quan đến cách các đối tượng giao tiếp và phân chia trách nhiệm.

| Pattern | Mô tả |
|---------|--------|
| [Observer](src/behavioral/observer/) | Định nghĩa quan hệ một-nhiều giữa các đối tượng, khi một đối tượng thay đổi thì các đối tượng phụ thuộc được thông báo |
| [Strategy](src/behavioral/strategy/) | Định nghĩa họ thuật toán, đóng gói từng thuật toán và cho phép hoán đổi |
| [Command](src/behavioral/command/) | Đóng gói yêu cầu thành đối tượng, cho phép tham số hóa và hỗ trợ undo |
| [Template Method](src/behavioral/template_method/) | Định nghĩa khung thuật toán, để subclass định nghĩa các bước cụ thể |
| [Iterator](src/behavioral/iterator/) | Cung cấp cách truy cập tuần tự các phần tử mà không lộ cấu trúc bên trong |

## 4. Architectural & Enterprise Patterns (Mẫu kiến trúc)
Các pattern được sử dụng trong hệ thống phân tán, microservices và bảo mật.

### Distributed System Patterns
| Pattern | Mô tả |
|---------|--------|
| [Saga](src/architectural/saga/) | Quản lý transaction phân tán qua chuỗi các bước có compensate |
| [Circuit Breaker](src/architectural/circuit_breaker/) | Ngắt mạch khi service lỗi liên tục, tránh cascading failure |
| [Event Sourcing](src/architectural/event_sourcing/) | Lưu mọi thay đổi dưới dạng event thay vì chỉ lưu trạng thái cuối |
| [CQRS](src/architectural/cqrs/) | Tách biệt model đọc và ghi để tối ưu hiệu năng |
| [Retry](src/architectural/retry/) | Tự động thử lại khi gặp lỗi tạm thời với backoff strategy |

### Security Patterns
| Pattern | Mô tả |
|---------|--------|
| [Authentication (JWT)](src/architectural/authentication/) | Xác thực người dùng bằng JWT Token |
| [Authorization (RBAC)](src/architectural/authorization/) | Phân quyền dựa trên vai trò (Role-Based Access Control) |
| [Rate Limiter](src/architectural/rate_limiter/) | Giới hạn số request để chống DDoS/brute force (Token Bucket) |

### API Patterns
| Pattern | Mô tả |
|---------|--------|
| [API Gateway](src/architectural/api_gateway/) | Điểm vào duy nhất cho tất cả request đến microservices |
| [Service Registry](src/architectural/service_registry/) | Đăng ký và khám phá service trong hệ thống phân tán |

## Cách sử dụng

Mỗi pattern nằm trong một package riêng với:
- **Code Java** có comment chi tiết bằng tiếng Việt
- **README.md** giải thích lý thuyết, sơ đồ và ví dụ thực tế
- **Class Demo** để chạy và xem kết quả

## Yêu cầu
- Java 17+
