package creational.builder;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * BUILDER PATTERN - Tạo đơn hàng (Order)
 *
 * Ví dụ thực tế: Đơn hàng e-commerce có nhiều thuộc tính,
 * một số bắt buộc (tên khách, sản phẩm), một số tùy chọn
 * (mã giảm giá, ghi chú, gói quà...).
 *
 * Thay vì constructor với 7-8 tham số, dùng Builder cho code sạch và dễ đọc.
 */
public class Order {

    // ========================================================================
    // Các thuộc tính của Order - tất cả đều PRIVATE FINAL (immutable)
    // Sau khi tạo xong, không thể thay đổi → an toàn hơn
    // ========================================================================
    private final String customerName;       // Bắt buộc
    private final List<String> items;        // Bắt buộc (ít nhất 1 sản phẩm)
    private final String shippingAddress;    // Tùy chọn
    private final String paymentMethod;      // Tùy chọn (mặc định: COD)
    private final String discountCode;       // Tùy chọn
    private final String note;               // Tùy chọn
    private final boolean giftWrap;          // Tùy chọn

    // ========================================================================
    // Constructor PRIVATE - chỉ Builder mới có thể tạo Order
    // ========================================================================
    private Order(Builder builder) {
        this.customerName = builder.customerName;
        this.items = Collections.unmodifiableList(builder.items); // Không cho sửa list
        this.shippingAddress = builder.shippingAddress;
        this.paymentMethod = builder.paymentMethod;
        this.discountCode = builder.discountCode;
        this.note = builder.note;
        this.giftWrap = builder.giftWrap;
    }

    // Getters
    public String getCustomerName() { return customerName; }
    public List<String> getItems() { return items; }
    public String getShippingAddress() { return shippingAddress; }
    public String getPaymentMethod() { return paymentMethod; }
    public String getDiscountCode() { return discountCode; }
    public String getNote() { return note; }
    public boolean isGiftWrap() { return giftWrap; }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("╔══════════════════════════════════╗\n");
        sb.append("║         ĐƠN HÀNG                ║\n");
        sb.append("╠══════════════════════════════════╣\n");
        sb.append("║ Khách hàng : ").append(customerName).append("\n");
        sb.append("║ Sản phẩm   : ").append(String.join(", ", items)).append("\n");
        sb.append("║ Địa chỉ    : ").append(shippingAddress != null ? shippingAddress : "Chưa có").append("\n");
        sb.append("║ Thanh toán : ").append(paymentMethod).append("\n");
        if (discountCode != null) {
            sb.append("║ Mã giảm giá: ").append(discountCode).append("\n");
        }
        if (note != null) {
            sb.append("║ Ghi chú    : ").append(note).append("\n");
        }
        sb.append("║ Gói quà    : ").append(giftWrap ? "Có" : "Không").append("\n");
        sb.append("╚══════════════════════════════════╝");
        return sb.toString();
    }

    // ========================================================================
    // BUILDER - Inner static class
    // Chịu trách nhiệm xây dựng đối tượng Order từng bước
    // ========================================================================
    public static class Builder {
        // Thuộc tính bắt buộc
        private final String customerName;
        private final List<String> items = new ArrayList<>();

        // Thuộc tính tùy chọn - có giá trị mặc định
        private String shippingAddress;
        private String paymentMethod = "COD";  // Mặc định: thanh toán khi nhận hàng
        private String discountCode;
        private String note;
        private boolean giftWrap = false;

        /**
         * Constructor của Builder - chỉ nhận tham số BẮT BUỘC
         */
        public Builder(String customerName) {
            this.customerName = customerName;
        }

        /**
         * Thêm sản phẩm vào đơn hàng
         * Trả về this để hỗ trợ method chaining
         */
        public Builder addItem(String item) {
            this.items.add(item);
            return this; // ← Trả về chính Builder để chain tiếp
        }

        public Builder shippingAddress(String address) {
            this.shippingAddress = address;
            return this;
        }

        public Builder paymentMethod(String method) {
            this.paymentMethod = method;
            return this;
        }

        public Builder discountCode(String code) {
            this.discountCode = code;
            return this;
        }

        public Builder note(String note) {
            this.note = note;
            return this;
        }

        public Builder giftWrap(boolean wrap) {
            this.giftWrap = wrap;
            return this;
        }

        /**
         * Tạo đối tượng Order cuối cùng
         * Validate dữ liệu trước khi tạo
         */
        public Order build() {
            // Validate: đơn hàng phải có ít nhất 1 sản phẩm
            if (items.isEmpty()) {
                throw new IllegalStateException("Đơn hàng phải có ít nhất 1 sản phẩm!");
            }
            return new Order(this);
        }
    }
}
