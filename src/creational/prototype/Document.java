package creational.prototype;

import java.util.ArrayList;
import java.util.List;

/**
 * PROTOTYPE PATTERN - Template tài liệu
 *
 * Ví dụ thực tế: Hệ thống quản lý tài liệu cho phép clone template
 * có sẵn (hợp đồng, báo cáo...) rồi chỉnh sửa, thay vì tạo mới từ đầu.
 *
 * Implement Cloneable để hỗ trợ clone.
 */
public class Document implements Cloneable {

    private String title;
    private String content;
    private String author;
    // List là kiểu tham chiếu → cần deep copy
    private List<String> tags;

    public Document(String title, String content, String author) {
        this.title = title;
        this.content = content;
        this.author = author;
        this.tags = new ArrayList<>();

        // Giả lập việc khởi tạo tốn thời gian (đọc template từ DB)
        System.out.println("[Prototype] Tạo tài liệu mới (tốn 2 giây đọc DB)...");
        try {
            Thread.sleep(100); // Giả lập delay
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    /**
     * DEEP CLONE - Tạo bản sao hoàn toàn độc lập
     *
     * Quan trọng: Phải clone cả các đối tượng tham chiếu (List, Map...)
     * Nếu chỉ shallow copy, bản sao và bản gốc sẽ chia sẻ cùng List → nguy hiểm!
     */
    @Override
    public Document clone() {
        try {
            Document cloned = (Document) super.clone();
            // DEEP COPY: tạo List mới, copy toàn bộ phần tử
            // Nếu bỏ dòng này → shallow copy → sửa tags bản sao sẽ ảnh hưởng bản gốc!
            cloned.tags = new ArrayList<>(this.tags);
            System.out.println("[Prototype] Clone tài liệu (nhanh, không cần đọc DB)");
            return cloned;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException("Clone failed", e);
        }
    }

    // Getters & Setters
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public List<String> getTags() { return tags; }
    public void addTag(String tag) { this.tags.add(tag); }

    @Override
    public String toString() {
        return String.format("Tài liệu: '%s' | Tác giả: %s | Tags: %s\n  Nội dung: %s",
                title, author, tags, content);
    }
}
