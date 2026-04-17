package structural.facade;

/** Hệ thống con 4 - Thông báo */
public class NotificationService {
    public void sendOrderConfirmation(String email, String orderId, String trackingCode) {
        System.out.println("  [Email] Gửi xác nhận đơn #" + orderId + " đến " + email);
        System.out.println("  [Email] → Mã tracking: " + trackingCode);
    }
}
