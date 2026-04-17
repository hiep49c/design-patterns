package structural.proxy;

/**
 * PROXY - Kiểm soát quyền truy cập tài liệu
 *
 * Proxy kiểm tra role của user trước khi cho phép thao tác:
 * - VIEWER: chỉ được xem
 * - EDITOR: được xem và sửa
 * - ADMIN: được xem, sửa và xóa
 *
 * Client dùng Proxy giống hệt RealDocumentService (cùng interface).
 */
public class DocumentServiceProxy implements DocumentService {

    private final RealDocumentService realService;
    private final String userRole;
    private final String userName;

    public DocumentServiceProxy(String userName, String userRole) {
        this.realService = new RealDocumentService();
        this.userName = userName;
        this.userRole = userRole;
    }

    @Override
    public String viewDocument(String docId) {
        // Mọi role đều được xem
        log("VIEW", docId);
        return realService.viewDocument(docId);
    }

    @Override
    public boolean editDocument(String docId, String content) {
        // Chỉ EDITOR và ADMIN được sửa
        if (!"EDITOR".equals(userRole) && !"ADMIN".equals(userRole)) {
            System.out.println("  ✗ TRUY CẬP BỊ TỪ CHỐI! " + userName
                    + " (role: " + userRole + ") không có quyền sửa tài liệu.");
            return false;
        }
        log("EDIT", docId);
        return realService.editDocument(docId, content);
    }

    @Override
    public boolean deleteDocument(String docId) {
        // Chỉ ADMIN được xóa
        if (!"ADMIN".equals(userRole)) {
            System.out.println("  ✗ TRUY CẬP BỊ TỪ CHỐI! " + userName
                    + " (role: " + userRole + ") không có quyền xóa tài liệu.");
            return false;
        }
        log("DELETE", docId);
        return realService.deleteDocument(docId);
    }

    /** Ghi log truy cập */
    private void log(String action, String docId) {
        System.out.println("  [LOG] " + userName + " (" + userRole + ") → "
                + action + " tài liệu " + docId);
    }
}
