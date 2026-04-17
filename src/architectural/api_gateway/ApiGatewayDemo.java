package architectural.api_gateway;

/**
 * DEMO - Minh họa API Gateway Pattern
 *
 * Chạy class này để thấy:
 * 1. Gateway điều hướng request đến đúng service
 * 2. Request không có token → 401 Unauthorized
 * 3. Path không tồn tại → 404 Not Found
 * 4. Mọi request đều được log
 */
public class ApiGatewayDemo {

    public static void main(String[] args) {
        System.out.println("=== API GATEWAY PATTERN DEMO ===\n");

        // Tạo gateway
        ApiGateway gateway = new ApiGateway();

        // Đăng ký các microservices
        gateway.registerRoute("/api/users",
                new ServiceEndpoint("User Service", "user-svc", 8081));
        gateway.registerRoute("/api/products",
                new ServiceEndpoint("Product Service", "product-svc", 8082));
        gateway.registerRoute("/api/orders",
                new ServiceEndpoint("Order Service", "order-svc", 8083));

        System.out.println();

        // 1. Request hợp lệ → điều hướng đến User Service
        gateway.handleRequest("client-1", "valid-token",
                "GET", "/api/users/123");

        // 2. Request hợp lệ → điều hướng đến Product Service
        gateway.handleRequest("client-1", "valid-token",
                "GET", "/api/products/search?q=laptop");

        // 3. Request hợp lệ → điều hướng đến Order Service
        gateway.handleRequest("client-1", "valid-token",
                "POST", "/api/orders");

        // 4. Request KHÔNG có token → 401
        gateway.handleRequest("client-2", null,
                "GET", "/api/users/456");

        // 5. Path không tồn tại → 404
        gateway.handleRequest("client-1", "valid-token",
                "GET", "/api/payments/789");
    }
}
