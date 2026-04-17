package creational.factory_method;

/**
 * FACTORY METHOD PATTERN - Product Interface
 *
 * Interface định nghĩa các hành vi chung cho mọi phương thức thanh toán.
 * Mọi loại thanh toán cụ thể (thẻ tín dụng, ví điện tử...) đều phải
 * implement interface này.
 */
public interface Payment {

    /**
     * Thực hiện thanh toán
     * @param amount số tiền cần thanh toán
     */
    void pay(double amount);

    /**
     * Hoàn tiền
     * @param amount số tiền hoàn lại
     */
    void refund(double amount);

    /**
     * Lấy tên phương thức thanh toán
     */
    String getPaymentMethod();
}
