package structural.decorator;

/**
 * Component Interface - Đồ uống
 * Tất cả đồ uống (cơ bản và decorator) đều implement interface này.
 */
public interface Beverage {
    /** Mô tả đồ uống */
    String getDescription();

    /** Giá tiền (VND) */
    double cost();
}
