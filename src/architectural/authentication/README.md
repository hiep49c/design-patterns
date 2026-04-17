# Authentication Pattern - JWT (JSON Web Token)

## Định nghĩa
Authentication (Xác thực) xác minh **"bạn là ai"**. JWT là một chuẩn mở để truyền thông tin xác thực giữa client và server dưới dạng token.

## Quy trình JWT

```
Client                          Server
  │                               │
  │  1. POST /login               │
  │  {username, password}         │
  ├──────────────────────────────►│
  │                               │  2. Xác thực credentials
  │  3. JWT Token                 │  3. Tạo JWT token
  │◄──────────────────────────────┤
  │                               │
  │  4. GET /api/data             │
  │  Header: Bearer <JWT>        │
  ├──────────────────────────────►│
  │                               │  5. Verify JWT
  │  6. Response data             │  6. Trả dữ liệu
  │◄──────────────────────────────┤
```

## Cấu trúc JWT
```
Header.Payload.Signature

Header:    {"alg": "HS256", "typ": "JWT"}
Payload:   {"sub": "user123", "role": "ADMIN", "exp": 1234567890}
Signature: HMACSHA256(base64(header) + "." + base64(payload), secret)
```

## Ưu điểm
- Stateless: server không cần lưu session
- Scalable: dễ dàng scale horizontal
- Cross-domain: hoạt động tốt với microservices

## Nhược điểm
- Không thể thu hồi token trước khi hết hạn (trừ khi dùng blacklist)
- Token size lớn hơn session ID
- Cần bảo vệ secret key cẩn thận
