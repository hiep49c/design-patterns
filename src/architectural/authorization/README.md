# Authorization Pattern - RBAC (Role-Based Access Control)

## Định nghĩa
Authorization (Phân quyền) xác định **"bạn được làm gì"**. RBAC gán quyền (permissions) cho vai trò (roles), rồi gán vai trò cho người dùng.

## Phân biệt Authentication vs Authorization
- **Authentication**: Bạn là AI? (xác thực danh tính)
- **Authorization**: Bạn được làm GÌ? (phân quyền)

## Mô hình RBAC

```
User ──► Role ──► Permission

Ví dụ:
  Nguyễn Văn A ──► ADMIN ──► [CREATE, READ, UPDATE, DELETE, MANAGE_USERS]
  Trần Thị B   ──► EDITOR ──► [CREATE, READ, UPDATE]
  Lê Văn C     ──► VIEWER ──► [READ]
```

## Ví dụ thực tế
**Hệ thống quản lý nội dung (CMS):**
- ADMIN: toàn quyền + quản lý user
- EDITOR: tạo, đọc, sửa bài viết
- VIEWER: chỉ đọc

## Ưu điểm
- Quản lý quyền tập trung qua role
- Dễ thêm/bớt quyền cho nhóm user
- Tuân thủ Principle of Least Privilege

## Nhược điểm
- Role explosion: quá nhiều role khi yêu cầu phức tạp
- Không linh hoạt bằng ABAC (Attribute-Based Access Control)
