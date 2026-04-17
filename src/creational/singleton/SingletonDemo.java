package creational.singleton;

/**
 * DEMO - Minh họa Singleton Pattern
 *
 * Chạy class này để thấy:
 * 1. Dù gọi getInstance() nhiều lần, chỉ có MỘT instance được tạo
 * 2. Mọi nơi trong ứng dụng đều dùng chung một đối tượng
 */
public class SingletonDemo {

    public static void main(String[] args) {
        System.out.println("=== SINGLETON PATTERN DEMO ===\n");

        // Lấy instance lần 1
        System.out.println("--- Lấy instance lần 1 ---");
        DatabaseConnection db1 = DatabaseConnection.getInstance();
        db1.connect();

        // Lấy instance lần 2 - sẽ KHÔNG tạo mới, dùng lại instance cũ
        System.out.println("\n--- Lấy instance lần 2 ---");
        DatabaseConnection db2 = DatabaseConnection.getInstance();
        db2.connect();

        // Chứng minh db1 và db2 là cùng một đối tượng
        System.out.println("\n--- Kiểm tra ---");
        System.out.println("db1 == db2 ? " + (db1 == db2));  // true
        System.out.println("db1.hashCode() = " + db1.hashCode());
        System.out.println("db2.hashCode() = " + db2.hashCode());
        System.out.println("Tổng số kết nối: " + db1.getConnectionCount()); // 2

        // Minh họa trong đa luồng
        System.out.println("\n--- Test đa luồng ---");
        Runnable task = () -> {
            DatabaseConnection db = DatabaseConnection.getInstance();
            System.out.println("Thread " + Thread.currentThread().getName()
                    + " -> hashCode: " + db.hashCode());
        };

        // Tạo 5 thread cùng lấy instance
        for (int i = 0; i < 5; i++) {
            new Thread(task, "T" + i).start();
        }
    }
}
