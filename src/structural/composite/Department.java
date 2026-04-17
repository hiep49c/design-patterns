package structural.composite;

import java.util.ArrayList;
import java.util.List;

/**
 * Composite - Phòng ban (chứa nhân viên và phòng ban con)
 *
 * Department có thể chứa Employee (leaf) hoặc Department khác (composite).
 * getSalary() tự động tính tổng lương đệ quy.
 */
public class Department implements OrganizationComponent {
    private final String name;
    private final List<OrganizationComponent> members = new ArrayList<>();

    public Department(String name) {
        this.name = name;
    }

    /** Thêm thành viên (nhân viên hoặc phòng ban con) */
    public void add(OrganizationComponent component) {
        members.add(component);
    }

    @Override
    public String getName() { return name; }

    /** Tính tổng lương đệ quy - tự động cộng lương tất cả thành viên */
    @Override
    public double getSalary() {
        return members.stream()
                .mapToDouble(OrganizationComponent::getSalary)
                .sum();
    }

    @Override
    public void showDetails(String indent) {
        System.out.printf("%s📁 %s (Tổng lương: %,.0f VND)%n",
                indent, name, getSalary());
        // Hiển thị đệ quy tất cả thành viên
        for (OrganizationComponent member : members) {
            member.showDetails(indent + "  ");
        }
    }
}
