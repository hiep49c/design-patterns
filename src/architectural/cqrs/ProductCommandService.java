package architectural.cqrs;

import java.util.HashMap;
import java.util.Map;

/**
 * COMMAND SERVICE - Xử lý ghi (Create, Update, Delete)
 *
 * Chịu trách nhiệm:
 * - Validation dữ liệu
 * - Business logic
 * - Lưu vào write store
 * - Đồng bộ sang read store
 */
public class ProductCommandService {

    // Write Store (giả lập database ghi)
    private final Map<String, Product> writeStore = new HashMap<>();
    // Tham chiếu đến Query Service để đồng bộ
    private final ProductQueryService queryService;

    public ProductCommandService(ProductQueryService queryService) {
        this.queryService = queryService;
    }

    /** Command: Tạo sản phẩm mới */
    public void createProduct(String id, String name, double price,
                              int stock, String categoryId) {
        // Validation
        if (price < 0) throw new IllegalArgumentException("Giá không được âm!");
        if (stock < 0) throw new IllegalArgumentException("Tồn kho không được âm!");

        Product product = new Product(id, name, price, stock, categoryId);
        writeStore.put(id, product);
        System.out.println("[Command] Tạo sản phẩm: " + name);

        // Đồng bộ sang Read Model
        syncToReadModel(product);
    }

    /** Command: Cập nhật giá */
    public void updatePrice(String id, double newPrice) {
        Product product = writeStore.get(id);
        if (product == null) throw new IllegalArgumentException("Không tìm thấy sản phẩm!");

        product.setPrice(newPrice);
        System.out.printf("[Command] Cập nhật giá %s: %,.0f VND%n", product.getName(), newPrice);

        syncToReadModel(product);
    }

    /** Command: Cập nhật tồn kho */
    public void updateStock(String id, int newStock) {
        Product product = writeStore.get(id);
        if (product == null) throw new IllegalArgumentException("Không tìm thấy sản phẩm!");

        product.setStock(newStock);
        System.out.printf("[Command] Cập nhật tồn kho %s: %d%n", product.getName(), newStock);

        syncToReadModel(product);
    }

    /** Đồng bộ Write Model → Read Model (denormalize) */
    private void syncToReadModel(Product product) {
        // Resolve categoryId → categoryName (giả lập)
        String categoryName = resolveCategoryName(product.getCategoryId());

        ProductView view = new ProductView(
                product.getId(), product.getName(), product.getPrice(),
                categoryName, product.getStock()
        );
        queryService.updateView(view);
    }

    /** Giả lập resolve category */
    private String resolveCategoryName(String categoryId) {
        Map<String, String> categories = Map.of(
                "CAT-01", "Điện thoại",
                "CAT-02", "Laptop",
                "CAT-03", "Phụ kiện"
        );
        return categories.getOrDefault(categoryId, "Khác");
    }
}
