package creational.prototype;

/**
 * DEMO - Minh họa Prototype Pattern
 *
 * Chạy class này để thấy:
 * 1. Tạo template gốc tốn thời gian (đọc DB)
 * 2. Clone template rất nhanh (không cần đọc DB)
 * 3. Bản sao độc lập với bản gốc (deep copy)
 */
public class PrototypeDemo {

    public static void main(String[] args) {
        System.out.println("=== PROTOTYPE PATTERN DEMO ===\n");

        // Bước 1: Tạo template gốc (tốn thời gian)
        System.out.println("--- Tạo template hợp đồng gốc ---");
        Document contractTemplate = new Document(
                "Hợp đồng lao động",
                "Điều 1: ... Điều 2: ... Điều 3: ...",
                "Phòng Nhân sự"
        );
        contractTemplate.addTag("hợp đồng");
        contractTemplate.addTag("nhân sự");
        System.out.println("Bản gốc: " + contractTemplate);

        // Bước 2: Clone template → nhanh hơn nhiều
        System.out.println("\n--- Clone cho nhân viên A ---");
        Document contractA = contractTemplate.clone();
        contractA.setTitle("HĐ Lao động - Nguyễn Văn A");
        contractA.setAuthor("Nguyễn Văn A");
        contractA.addTag("2024");
        System.out.println("Bản A: " + contractA);

        // Bước 3: Clone thêm bản nữa
        System.out.println("\n--- Clone cho nhân viên B ---");
        Document contractB = contractTemplate.clone();
        contractB.setTitle("HĐ Lao động - Trần Thị B");
        contractB.setAuthor("Trần Thị B");
        System.out.println("Bản B: " + contractB);

        // Bước 4: Chứng minh deep copy - bản gốc KHÔNG bị ảnh hưởng
        System.out.println("\n--- Kiểm tra deep copy ---");
        System.out.println("Tags bản gốc: " + contractTemplate.getTags());  // [hợp đồng, nhân sự]
        System.out.println("Tags bản A  : " + contractA.getTags());          // [hợp đồng, nhân sự, 2024]
        System.out.println("Tags bản B  : " + contractB.getTags());          // [hợp đồng, nhân sự]
        System.out.println("→ Bản gốc không bị ảnh hưởng khi sửa bản sao!");
    }
}
