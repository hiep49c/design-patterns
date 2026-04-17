package architectural.service_registry;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

/**
 * SERVICE REGISTRY - Danh bạ trung tâm cho microservices
 *
 * Chức năng:
 * 1. Register: service tự đăng ký khi khởi động
 * 2. Deregister: service hủy đăng ký khi shutdown
 * 3. Discover: tìm instance của service theo tên
 * 4. Health Check: loại bỏ instance không khỏe
 * 5. Load Balance: round-robin giữa các instance
 */
public class ServiceRegistry {

    // Registry: serviceName → danh sách instances
    private final Map<String, List<ServiceInstance>> registry = new ConcurrentHashMap<>();

    // Round-robin counter cho load balancing
    private final Map<String, AtomicInteger> roundRobinCounters = new ConcurrentHashMap<>();

    /** Đăng ký service instance */
    public void register(ServiceInstance instance) {
        registry.computeIfAbsent(instance.getServiceName(), k -> new ArrayList<>())
                .add(instance);
        System.out.println("[Registry] ✓ Đăng ký: " + instance);
    }

    /** Hủy đăng ký */
    public void deregister(String instanceId) {
        registry.values().forEach(instances ->
                instances.removeIf(i -> {
                    if (i.getInstanceId().equals(instanceId)) {
                        System.out.println("[Registry] ✗ Hủy đăng ký: " + i);
                        return true;
                    }
                    return false;
                })
        );
    }

    /** Tìm tất cả instance khỏe mạnh của service */
    public List<ServiceInstance> discover(String serviceName) {
        List<ServiceInstance> instances = registry.getOrDefault(serviceName, List.of());
        return instances.stream()
                .filter(ServiceInstance::isHealthy)
                .collect(Collectors.toList());
    }

    /**
     * Lấy 1 instance với Round-Robin Load Balancing
     * Mỗi lần gọi sẽ trả về instance tiếp theo trong danh sách
     */
    public ServiceInstance discoverOne(String serviceName) {
        List<ServiceInstance> healthy = discover(serviceName);
        if (healthy.isEmpty()) {
            System.out.println("[Registry] Không tìm thấy instance nào cho: " + serviceName);
            return null;
        }

        // Round-robin: lấy instance tiếp theo
        AtomicInteger counter = roundRobinCounters
                .computeIfAbsent(serviceName, k -> new AtomicInteger(0));
        int index = counter.getAndIncrement() % healthy.size();

        ServiceInstance selected = healthy.get(index);
        System.out.println("[Registry] Discover " + serviceName
                + " → " + selected.getInstanceId() + " (" + selected.getUrl() + ")");
        return selected;
    }

    /** Health check - đánh dấu instance không khỏe */
    public void markUnhealthy(String instanceId) {
        registry.values().stream()
                .flatMap(List::stream)
                .filter(i -> i.getInstanceId().equals(instanceId))
                .forEach(i -> {
                    i.setHealthy(false);
                    System.out.println("[Registry] ⚠ Đánh dấu UNHEALTHY: " + i);
                });
    }

    /** Hiển thị toàn bộ registry */
    public void printRegistry() {
        System.out.println("\n┌─── Service Registry ───────────────────────┐");
        registry.forEach((name, instances) -> {
            System.out.println("│ " + name + " (" + instances.size() + " instances):");
            instances.forEach(i -> System.out.println("│   " + i));
        });
        System.out.println("└────────────────────────────────────────────┘");
    }
}
