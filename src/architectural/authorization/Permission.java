package architectural.authorization;

/** Các quyền trong hệ thống */
public enum Permission {
    READ("Đọc"),
    CREATE("Tạo mới"),
    UPDATE("Cập nhật"),
    DELETE("Xóa"),
    MANAGE_USERS("Quản lý người dùng"),
    VIEW_REPORTS("Xem báo cáo"),
    EXPORT_DATA("Xuất dữ liệu");

    private final String description;

    Permission(String description) {
        this.description = description;
    }

    public String getDescription() { return description; }
}
