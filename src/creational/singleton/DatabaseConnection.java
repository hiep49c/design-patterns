package creational.singleton;

/**
 * SINGLETON PATTERN - Quản lý kết nối Database
 *
 * Ví dụ thực tế: Trong ứng dụng, chúng ta chỉ muốn có MỘT connection pool
 * duy nhất để quản lý kết nối đến database, tránh lãng phí tài nguyên.
 *
 * Cách triển khai: Double-Checked Locking (Thread-safe + Lazy Initialization)
 */
public class DatabaseConnection {

    // ========================================================================
    // 1. Biến static giữ instance duy nhất
    //    - volatile: đảm bảo mọi thread đều thấy giá trị mới nhất
    //    - Không dùng volatile có thể gây lỗi do CPU cache trong đa luồng
    // ========================================================================
    private static volatile DatabaseConnection instance;

    // Các thuộc tính của kết nối database
    private final String url;
    private int connectionCount;

    // ========================================================================
    // 2. Constructor PRIVATE - không cho phép tạo instance từ bên ngoài
    //    Đây là điểm mấu chốt của Singleton Pattern
    // ========================================================================
    private DatabaseConnection() {
        this.url = "jdbc:mysql://localhost:3306/mydb";
        this.connectionCount = 0;
        System.out.println("[Singleton] Khởi tạo DatabaseConnection - URL: " + url);
    }

    // ========================================================================
    // 3. Phương thức static để lấy instance duy nhất
    //    Double-Checked Locking: kiểm tra 2 lần để tránh tạo nhiều instance
    //    trong môi trường đa luồng (multi-thread)
    //
    //    Luồng hoạt động:
    //    - Lần kiểm tra 1 (không synchronized): tránh lock không cần thiết
    //    - Lần kiểm tra 2 (trong synchronized): đảm bảo chỉ 1 thread tạo instance
    // ========================================================================
    public static DatabaseConnection getInstance() {
        // Kiểm tra lần 1: nếu đã có instance thì trả về luôn (không cần lock)
        if (instance == null) {
            // Chỉ synchronized khi instance chưa được tạo
            synchronized (DatabaseConnection.class) {
                // Kiểm tra lần 2: thread khác có thể đã tạo instance
                // trong khi thread này đang chờ lock
                if (instance == null) {
                    instance = new DatabaseConnection();
                }
            }
        }
        return instance;
    }

    // ========================================================================
    // 4. Các phương thức nghiệp vụ
    // ========================================================================

    /**
     * Mô phỏng việc tạo kết nối đến database
     */
    public void connect() {
        connectionCount++;
        System.out.println("[Singleton] Kết nối #" + connectionCount + " đến " + url);
    }

    /**
     * Lấy số lượng kết nối đã tạo
     */
    public int getConnectionCount() {
        return connectionCount;
    }

    /**
     * Lấy URL database
     */
    public String getUrl() {
        return url;
    }
}
