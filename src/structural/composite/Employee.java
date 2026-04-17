package structural.composite;

/** Leaf - Nhân viên (không chứa thành phần con) */
public class Employee implements OrganizationComponent {
    private final String name;
    private final String position;
    private final double salary;

    public Employee(String name, String position, double salary) {
        this.name = name;
        this.position = position;
        this.salary = salary;
    }

    @Override
    public String getName() { return name; }

    @Override
    public double getSalary() { return salary; }

    @Override
    public void showDetails(String indent) {
        System.out.printf("%s👤 %s (%s) - Lương: %,.0f VND%n",
                indent, name, position, salary);
    }
}
