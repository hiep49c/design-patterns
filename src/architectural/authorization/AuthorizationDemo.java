package architectural.authorization;

/**
 * DEMO - Minh họa Authorization Pattern (RBAC)
 *
 * Chạy class này để thấy:
 * 1. ADMIN: toàn quyền
 * 2. EDITOR: đọc, tạo, sửa - KHÔNG được xóa và quản lý user
 * 3. VIEWER: chỉ đọc - KHÔNG được tạo, sửa, xóa
 */
public class AuthorizationDemo {

    public static void main(String[] args) {
        System.out.println("=== AUTHORIZATION PATTERN DEMO (RBAC) ===\n");

        AuthorizationService authService = new AuthorizationService();
        ContentManagementService cms = new ContentManagementService(authService);

        // Tạo users với các role khác nhau
        User admin = new User("U001", "Nguyễn Văn A", Role.ADMIN);
        User editor = new User("U002", "Trần Thị B", Role.EDITOR);
        User viewer = new User("U003", "Lê Văn C", Role.VIEWER);

        // Hiển thị quyền của từng role
        System.out.println("--- Bảng phân quyền ---");
        for (Role role : Role.values()) {
            System.out.println("  " + role.getDescription() + " (" + role + "): "
                    + role.getPermissions());
        }

        // -------------------------------------------------------
        // Test ADMIN - toàn quyền
        // -------------------------------------------------------
        System.out.println("\n╔══ Test ADMIN: " + admin + " ══╗");
        cms.readArticle(admin, "ART-001");
        cms.createArticle(admin, "Bài viết mới");
        cms.deleteArticle(admin, "ART-002");
        cms.manageUsers(admin);

        // -------------------------------------------------------
        // Test EDITOR - đọc, tạo, sửa
        // -------------------------------------------------------
        System.out.println("╔══ Test EDITOR: " + editor + " ══╗");
        cms.readArticle(editor, "ART-001");
        cms.createArticle(editor, "Bài viết của Editor");

        // Editor thử xóa → bị từ chối
        try {
            cms.deleteArticle(editor, "ART-001");
        } catch (SecurityException e) {
            System.out.println("    ⚠ " + e.getMessage() + "\n");
        }

        // -------------------------------------------------------
        // Test VIEWER - chỉ đọc
        // -------------------------------------------------------
        System.out.println("╔══ Test VIEWER: " + viewer + " ══╗");
        cms.readArticle(viewer, "ART-001");

        // Viewer thử tạo bài → bị từ chối
        try {
            cms.createArticle(viewer, "Bài viết trái phép");
        } catch (SecurityException e) {
            System.out.println("    ⚠ " + e.getMessage() + "\n");
        }

        // Viewer thử quản lý user → bị từ chối
        try {
            cms.manageUsers(viewer);
        } catch (SecurityException e) {
            System.out.println("    ⚠ " + e.getMessage() + "\n");
        }
    }
}
