package structural.facade;

/** Hệ thống con 2 - Xử lý thanh toán */
public class PaymentService {
    public boolean processPayment(String customerId, double amount) {
        System.out.println("  [Thanh toán] Xử lý " + amount + " VND cho khách " + customerId);
        System.out.println("  [Thanh toán] → Thanh toán thành công!");
        return true;
    }
}
