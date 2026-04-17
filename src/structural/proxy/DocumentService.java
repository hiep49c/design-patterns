package structural.proxy;

/** Subject Interface - Dịch vụ tài liệu */
public interface DocumentService {
    String viewDocument(String docId);
    boolean editDocument(String docId, String content);
    boolean deleteDocument(String docId);
}
