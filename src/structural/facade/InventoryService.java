package structural.facade;

/** Hệ thống con 1 - Quản lý tồn kho */
public class InventoryService {
    public boolean checkStock(String productId, int quantity) {
        System.out.println("  [Kho] Kiểm tra tồn kho: " + productId + " x" + quantity);
        System.out.println("  [Kho] → Còn hàng!");
        return true;
    }

    public void reduceStock(String productId, int quantity) {
        System.out.println("  [Kho] Trừ tồn kho: " + productId + " x" + quantity);
    }
}
