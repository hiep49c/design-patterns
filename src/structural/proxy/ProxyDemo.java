package structural.proxy;

/**
 * DEMO - Minh họa Proxy Pattern
 *
 * Chạy class này để thấy:
 * 1. VIEWER chỉ xem được, không sửa/xóa được
 * 2. EDITOR xem và sửa được, không xóa được
 * 3. ADMIN làm được tất cả
 * 4. Mọi thao tác đều được ghi log
 */
public class ProxyDemo {

    static void testAccess(DocumentService service, String role) {
        System.out.println("--- Test với role: " + role + " ---");

        // Thử xem
        String content = service.viewDocument("DOC-001");
        System.out.println("  Kết quả xem: " + content);

        // Thử sửa
        service.editDocument("DOC-001", "Nội dung mới");

        // Thử xóa
        service.deleteDocument("DOC-001");

        System.out.println();
    }

    public static void main(String[] args) {
        System.out.println("=== PROXY PATTERN DEMO ===\n");

        // User 1: Viewer - chỉ xem được
        DocumentService viewerService = new DocumentServiceProxy("Nguyễn Văn A", "VIEWER");
        testAccess(viewerService, "VIEWER");

        // User 2: Editor - xem và sửa được
        DocumentService editorService = new DocumentServiceProxy("Trần Thị B", "EDITOR");
        testAccess(editorService, "EDITOR");

        // User 3: Admin - làm được tất cả
        DocumentService adminService = new DocumentServiceProxy("Lê Văn C", "ADMIN");
        testAccess(adminService, "ADMIN");
    }
}
