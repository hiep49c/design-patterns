package structural.composite;

/**
 * DEMO - Minh họa Composite Pattern
 *
 * Cơ cấu tổ chức:
 * Công ty ABC
 * ├── Phòng Kỹ thuật
 * │   ├── Team Backend
 * │   │   ├── Anh A (Senior Dev)
 * │   │   └── Chị B (Junior Dev)
 * │   └── Team Frontend
 * │       └── Anh C (Frontend Dev)
 * └── Phòng Kinh doanh
 *     ├── Chị D (Sales Manager)
 *     └── Anh E (Sales Executive)
 */
public class CompositeDemo {

    public static void main(String[] args) {
        System.out.println("=== COMPOSITE PATTERN DEMO ===\n");

        // Tạo nhân viên (Leaf)
        Employee devA = new Employee("Nguyễn Văn A", "Senior Dev", 30000000);
        Employee devB = new Employee("Trần Thị B", "Junior Dev", 15000000);
        Employee devC = new Employee("Lê Văn C", "Frontend Dev", 22000000);
        Employee salesD = new Employee("Phạm Thị D", "Sales Manager", 25000000);
        Employee salesE = new Employee("Hoàng Văn E", "Sales Executive", 18000000);

        // Tạo phòng ban (Composite)
        Department backendTeam = new Department("Team Backend");
        backendTeam.add(devA);
        backendTeam.add(devB);

        Department frontendTeam = new Department("Team Frontend");
        frontendTeam.add(devC);

        Department techDept = new Department("Phòng Kỹ thuật");
        techDept.add(backendTeam);   // Phòng ban chứa phòng ban con
        techDept.add(frontendTeam);

        Department salesDept = new Department("Phòng Kinh doanh");
        salesDept.add(salesD);
        salesDept.add(salesE);

        Department company = new Department("Công ty ABC");
        company.add(techDept);
        company.add(salesDept);

        // Hiển thị toàn bộ cơ cấu tổ chức
        company.showDetails("");

        // Tính lương từng cấp - cùng method getSalary() cho mọi cấp
        System.out.println("\n--- Tổng lương theo cấp ---");
        System.out.printf("Toàn công ty    : %,.0f VND%n", company.getSalary());
        System.out.printf("Phòng Kỹ thuật  : %,.0f VND%n", techDept.getSalary());
        System.out.printf("Team Backend    : %,.0f VND%n", backendTeam.getSalary());
        System.out.printf("Nhân viên A     : %,.0f VND%n", devA.getSalary());
    }
}
