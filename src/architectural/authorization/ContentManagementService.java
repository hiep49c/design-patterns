package architectural.authorization;

/**
 * Service được bảo vệ bởi RBAC
 *
 * Mỗi method kiểm tra quyền TRƯỚC khi thực hiện.
 * Nếu không có quyền → throw SecurityException.
 */
public class ContentManagementService {

    private final AuthorizationService authService;

    public ContentManagementService(AuthorizationService authService) {
        this.authService = authService;
    }

    public void readArticle(User user, String articleId) {
        authService.requirePermission(user, Permission.READ);
        System.out.println("    → Đọc bài viết: " + articleId + "\n");
    }

    public void createArticle(User user, String title) {
        authService.requirePermission(user, Permission.CREATE);
        System.out.println("    → Tạo bài viết: " + title + "\n");
    }

    public void updateArticle(User user, String articleId, String newContent) {
        authService.requirePermission(user, Permission.UPDATE);
        System.out.println("    → Cập nhật bài viết: " + articleId + "\n");
    }

    public void deleteArticle(User user, String articleId) {
        authService.requirePermission(user, Permission.DELETE);
        System.out.println("    → Xóa bài viết: " + articleId + "\n");
    }

    public void manageUsers(User user) {
        authService.requirePermission(user, Permission.MANAGE_USERS);
        System.out.println("    → Mở trang quản lý người dùng\n");
    }
}
