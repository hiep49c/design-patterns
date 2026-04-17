package architectural.service_registry;

/**
 * DEMO - Minh họa Service Registry Pattern
 *
 * Chạy class này để thấy:
 * 1. Service tự đăng ký khi khởi động
 * 2. Client tra cứu Registry để tìm service
 * 3. Load balancing round-robin giữa các instance
 * 4. Instance lỗi bị loại khỏi danh sách
 */
public class ServiceRegistryDemo {

    public static void main(String[] args) {
        System.out.println("=== SERVICE REGISTRY PATTERN DEMO ===\n");

        ServiceRegistry registry = new ServiceRegistry();

        // -------------------------------------------------------
        // 1. Các service tự đăng ký
        // -------------------------------------------------------
        System.out.println("--- Đăng ký services ---");
        registry.register(new ServiceInstance("user-1", "user-service", "10.0.0.1", 8081));
        registry.register(new ServiceInstance("user-2", "user-service", "10.0.0.2", 8081));
        registry.register(new ServiceInstance("user-3", "user-service", "10.0.0.3", 8081));

        registry.register(new ServiceInstance("order-1", "order-service", "10.0.1.1", 8082));
        registry.register(new ServiceInstance("order-2", "order-service", "10.0.1.2", 8082));

        registry.register(new ServiceInstance("payment-1", "payment-service", "10.0.2.1", 8083));

        // Hiển thị registry
        registry.printRegistry();

        // -------------------------------------------------------
        // 2. Client discover service với Round-Robin Load Balancing
        // -------------------------------------------------------
        System.out.println("\n--- Discover user-service (Round-Robin) ---");
        for (int i = 1; i <= 6; i++) {
            System.out.print("  Request " + i + ": ");
            registry.discoverOne("user-service");
        }

        // -------------------------------------------------------
        // 3. Một instance bị lỗi → health check đánh dấu unhealthy
        // -------------------------------------------------------
        System.out.println("\n--- Health Check: user-2 bị lỗi ---");
        registry.markUnhealthy("user-2");

        // Discover lại → chỉ còn 2 instance khỏe
        System.out.println("\n--- Discover sau health check ---");
        for (int i = 1; i <= 4; i++) {
            System.out.print("  Request " + i + ": ");
            registry.discoverOne("user-service");
        }

        // -------------------------------------------------------
        // 4. Service shutdown → hủy đăng ký
        // -------------------------------------------------------
        System.out.println("\n--- user-3 shutdown ---");
        registry.deregister("user-3");

        registry.printRegistry();
    }
}
