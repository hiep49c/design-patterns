package architectural.service_registry;

/**
 * Đại diện cho một instance của service
 */
public class ServiceInstance {
    private final String instanceId;
    private final String serviceName;
    private final String host;
    private final int port;
    private boolean healthy;

    public ServiceInstance(String instanceId, String serviceName, String host, int port) {
        this.instanceId = instanceId;
        this.serviceName = serviceName;
        this.host = host;
        this.port = port;
        this.healthy = true;
    }

    public String getInstanceId() { return instanceId; }
    public String getServiceName() { return serviceName; }
    public String getHost() { return host; }
    public int getPort() { return port; }
    public boolean isHealthy() { return healthy; }
    public void setHealthy(boolean healthy) { this.healthy = healthy; }

    public String getUrl() {
        return "http://" + host + ":" + port;
    }

    @Override
    public String toString() {
        String status = healthy ? "✓ UP" : "✗ DOWN";
        return String.format("%s [%s] %s:%d %s", instanceId, serviceName, host, port, status);
    }
}
