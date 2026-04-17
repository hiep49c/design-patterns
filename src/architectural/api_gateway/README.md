# API Gateway Pattern

## Định nghĩa
API Gateway là **điểm vào duy nhất** (single entry point) cho tất cả request từ client đến hệ thống microservices. Nó đóng vai trò trung gian, điều hướng request đến đúng service.

## Vấn đề giải quyết
Trong microservices, client phải biết địa chỉ của từng service → phức tạp, không an toàn. API Gateway giải quyết bằng cách:
- Cung cấp MỘT endpoint duy nhất
- Điều hướng (routing) đến đúng service
- Xử lý cross-cutting concerns (auth, logging, rate limiting)

## Chức năng chính

```
Client ──► API Gateway ──┬──► User Service
                         ├──► Product Service
                         ├──► Order Service
                         └──► Payment Service

Gateway xử lý:
✓ Routing (điều hướng)
✓ Authentication (xác thực)
✓ Rate Limiting (giới hạn request)
✓ Load Balancing (cân bằng tải)
✓ Logging (ghi log)
✓ Response Aggregation (gộp response)
```

## Ưu điểm
- Client đơn giản (chỉ biết 1 endpoint)
- Tập trung xử lý auth, logging, rate limiting
- Ẩn cấu trúc microservices khỏi client

## Nhược điểm
- Single point of failure (cần HA)
- Tăng latency do thêm 1 hop
- Có thể trở thành bottleneck
