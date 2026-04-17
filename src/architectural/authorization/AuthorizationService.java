package architectural.authorization;

/**
 * AUTHORIZATION SERVICE - Kiểm tra quyền truy cập
 *
 * Được gọi TRƯỚC khi thực hiện bất kỳ thao tác nào.
 * Kiểm tra user có permission cần thiết không dựa trên role.
 */
public class AuthorizationService {

    /**
     * Kiểm tra user có quyền thực hiện hành động không
     *
     * @param user       người dùng hiện tại
     * @param permission quyền cần kiểm tra
     * @return true nếu được phép
     */
    public boolean hasPermission(User user, Permission permission) {
        boolean allowed = user.getRole().hasPermission(permission);

        String status = allowed ? "✓ CHO PHÉP" : "✗ TỪ CHỐI";
        System.out.printf("  [RBAC] %s | %s | Quyền: %s (%s) | Role: %s%n",
                status, user.getName(), permission, permission.getDescription(),
                user.getRole().getDescription());

        return allowed;
    }

    /**
     * Kiểm tra và throw exception nếu không có quyền
     * Dùng trong các method cần bảo vệ
     */
    public void requirePermission(User user, Permission permission) {
        if (!hasPermission(user, permission)) {
            throw new SecurityException(
                    "Access Denied! " + user.getName()
                            + " không có quyền " + permission.getDescription()
            );
        }
    }
}
