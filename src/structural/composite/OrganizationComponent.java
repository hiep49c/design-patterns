package structural.composite;

/** Component Interface - Thành phần trong tổ chức */
public interface OrganizationComponent {
    String getName();
    double getSalary();
    void showDetails(String indent);
}
