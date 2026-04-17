package architectural.cqrs;

/**
 * Read Model - View sản phẩm (denormalized, tối ưu cho hiển thị)
 *
 * Khác với Write Model:
 * - Có sẵn tên category (không cần JOIN)
 * - Có trạng thái còn hàng/hết hàng
 * - Đã format sẵn giá
 */
public class ProductView {
    private final String id;
    private final String name;
    private final String formattedPrice;
    private final String categoryName;  // Đã resolve sẵn, không cần JOIN
    private final String stockStatus;
    private final int stock;

    public ProductView(String id, String name, double price,
                       String categoryName, int stock) {
        this.id = id;
        this.name = name;
        this.formattedPrice = String.format("%,.0f VND", price);
        this.categoryName = categoryName;
        this.stock = stock;
        this.stockStatus = stock > 0 ? "Còn hàng (" + stock + ")" : "Hết hàng";
    }

    @Override
    public String toString() {
        return String.format("  %-8s | %-20s | %15s | %-12s | %s",
                id, name, formattedPrice, categoryName, stockStatus);
    }

    public String getId() { return id; }
    public String getName() { return name; }
}
