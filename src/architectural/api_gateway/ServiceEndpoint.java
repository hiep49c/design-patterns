package architectural.api_gateway;

/**
 * Đại diện cho một microservice endpoint
 */
public class ServiceEndpoint {
    private final String serviceName;
    private final String host;
    private final int port;

    public ServiceEndpoint(String serviceName, String host, int port) {
        this.serviceName = serviceName;
        this.host = host;
        this.port = port;
    }

    /** Giả lập gọi service và trả về response */
    public String handleRequest(String path, String method) {
        System.out.printf("    [%s] %s %s → %s:%d%s%n",
                serviceName, method, path, host, port, path);
        return String.format("{\"service\":\"%s\",\"status\":\"OK\",\"path\":\"%s\"}",
                serviceName, path);
    }

    public String getServiceName() { return serviceName; }

    @Override
    public String toString() {
        return serviceName + " (" + host + ":" + port + ")";
    }
}
