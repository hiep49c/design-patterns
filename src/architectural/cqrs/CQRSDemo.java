package architectural.cqrs;

import java.util.List;

/**
 * DEMO - Minh họa CQRS Pattern
 *
 * Chạy class này để thấy:
 * 1. Command Service xử lý ghi (validation, business logic)
 * 2. Query Service xử lý đọc (denormalized, nhanh)
 * 3. Hai model độc lập, tối ưu cho mục đích riêng
 */
public class CQRSDemo {

    public static void main(String[] args) {
        System.out.println("=== CQRS PATTERN DEMO ===\n");

        // Tạo services
        ProductQueryService queryService = new ProductQueryService();
        ProductCommandService commandService = new ProductCommandService(queryService);

        // --- COMMAND: Tạo sản phẩm ---
        System.out.println("--- Ghi dữ liệu (Command) ---");
        commandService.createProduct("P001", "iPhone 15 Pro", 28990000, 50, "CAT-01");
        commandService.createProduct("P002", "Samsung Galaxy S24", 22990000, 30, "CAT-01");
        commandService.createProduct("P003", "MacBook Pro M3", 45990000, 15, "CAT-02");
        commandService.createProduct("P004", "AirPods Pro", 5990000, 100, "CAT-03");
        commandService.createProduct("P005", "Ốp lưng iPhone", 199000, 0, "CAT-03");

        // --- QUERY: Đọc dữ liệu ---
        System.out.println("\n--- Đọc dữ liệu (Query) ---");
        System.out.println("\nTất cả sản phẩm:");
        System.out.println("  " + "-".repeat(80));
        for (ProductView view : queryService.getAllProducts()) {
            System.out.println(view);
        }

        // --- QUERY: Tìm kiếm ---
        System.out.println("\nTìm kiếm 'Pro':");
        List<ProductView> results = queryService.searchByName("Pro");
        for (ProductView view : results) {
            System.out.println(view);
        }

        // --- COMMAND: Cập nhật ---
        System.out.println("\n--- Cập nhật (Command) ---");
        commandService.updatePrice("P001", 25990000);
        commandService.updateStock("P005", 200);

        // --- QUERY: Đọc lại sau cập nhật ---
        System.out.println("\nSau cập nhật:");
        System.out.println(queryService.getById("P001"));
        System.out.println(queryService.getById("P005"));
    }
}
