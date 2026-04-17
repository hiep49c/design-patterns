package structural.proxy;

/** Real Subject - Dịch vụ tài liệu thực sự */
public class RealDocumentService implements DocumentService {

    @Override
    public String viewDocument(String docId) {
        System.out.println("  [DB] Đọc tài liệu " + docId + " từ database...");
        return "Nội dung tài liệu " + docId;
    }

    @Override
    public boolean editDocument(String docId, String content) {
        System.out.println("  [DB] Cập nhật tài liệu " + docId + ": " + content);
        return true;
    }

    @Override
    public boolean deleteDocument(String docId) {
        System.out.println("  [DB] Xóa tài liệu " + docId);
        return true;
    }
}
