package structural.facade;

/** Hệ thống con 3 - Vận chuyển */
public class ShippingService {
    public String createShipment(String orderId, String address) {
        System.out.println("  [Vận chuyển] Tạo đơn ship cho #" + orderId + " → " + address);
        String trackingCode = "VN" + System.currentTimeMillis();
        System.out.println("  [Vận chuyển] → Mã tracking: " + trackingCode);
        return trackingCode;
    }
}
