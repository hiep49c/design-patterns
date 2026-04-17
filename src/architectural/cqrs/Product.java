package architectural.cqrs;

/** Write Model - Sản phẩm (chuẩn hóa, có validation) */
public class Product {
    private final String id;
    private String name;
    private double price;
    private int stock;
    private String categoryId; // Chỉ lưu ID, không lưu tên category

    public Product(String id, String name, double price, int stock, String categoryId) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.stock = stock;
        this.categoryId = categoryId;
    }

    // Getters & Setters
    public String getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }
    public String getCategoryId() { return categoryId; }
}
