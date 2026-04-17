package architectural.api_gateway;

import java.util.HashMap;
import java.util.Map;

/**
 * API GATEWAY - Điểm vào duy nhất cho microservices
 *
 * Xử lý:
 * 1. Routing: điều hướng request đến đúng service dựa trên path
 * 2. Authentication: kiểm tra token trước khi cho qua
 * 3. Rate Limiting: giới hạn request
 * 4. Logging: ghi log mọi request
 */
public class ApiGateway {

    // Bảng routing: path prefix → service
    private final Map<String, ServiceEndpoint> routeTable = new HashMap<>();

    // Giả lập rate limiting đơn giản
    private final Map<String, Integer> requestCounts = new HashMap<>();
    private static final int MAX_REQUESTS_PER_CLIENT = 10;

    /** Đăng ký route: path prefix → service */
    public void registerRoute(String pathPrefix, ServiceEndpoint service) {
        routeTable.put(pathPrefix, service);
        System.out.println("[Gateway] Đăng ký route: " + pathPrefix + " → " + service);
    }

    /**
     * Xử lý request từ client
     *
     * Pipeline: Logging → Rate Limit → Auth → Routing → Service
     */
    public String handleRequest(String clientId, String token,
                                String method, String path) {
        System.out.println("\n══════════════════════════════════════");
        System.out.printf("[Gateway] %s %s (client: %s)%n", method, path, clientId);

        // 1. Logging
        System.out.println("  ① Logging: Ghi log request");

        // 2. Rate Limiting
        int count = requestCounts.getOrDefault(clientId, 0) + 1;
        requestCounts.put(clientId, count);
        if (count > MAX_REQUESTS_PER_CLIENT) {
            System.out.println("  ② Rate Limit: ✗ 429 Too Many Requests");
            return "{\"error\":\"429 Too Many Requests\"}";
        }
        System.out.println("  ② Rate Limit: ✓ OK (" + count + "/" + MAX_REQUESTS_PER_CLIENT + ")");

        // 3. Authentication (kiểm tra token đơn giản)
        if (token == null || token.isEmpty()) {
            System.out.println("  ③ Auth: ✗ 401 Unauthorized - Thiếu token");
            return "{\"error\":\"401 Unauthorized\"}";
        }
        System.out.println("  ③ Auth: ✓ Token hợp lệ");

        // 4. Routing - tìm service phù hợp
        ServiceEndpoint service = findService(path);
        if (service == null) {
            System.out.println("  ④ Routing: ✗ 404 Not Found - Không tìm thấy service");
            return "{\"error\":\"404 Not Found\"}";
        }
        System.out.println("  ④ Routing: → " + service.getServiceName());

        // 5. Forward request đến service
        String response = service.handleRequest(path, method);
        System.out.println("[Gateway] Response: " + response);
        return response;
    }

    /** Tìm service dựa trên path prefix */
    private ServiceEndpoint findService(String path) {
        for (Map.Entry<String, ServiceEndpoint> entry : routeTable.entrySet()) {
            if (path.startsWith(entry.getKey())) {
                return entry.getValue();
            }
        }
        return null;
    }
}
