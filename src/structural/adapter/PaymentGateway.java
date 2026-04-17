package structural.adapter;

/**
 * Target Interface - Interface mà hệ thống của chúng ta mong đợi
 * Tất cả payment gateway trong hệ thống đều phải implement interface này.
 */
public interface PaymentGateway {
    /** Thanh toán với số tiền (VND) */
    boolean pay(double amountVND);

    /** Lấy tên gateway */
    String getGatewayName();
}
