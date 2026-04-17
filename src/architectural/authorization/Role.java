package architectural.authorization;

import java.util.Collections;
import java.util.Set;

/**
 * Vai trò - gom nhóm các quyền lại
 * Mỗi role có một tập permissions cố định.
 */
public enum Role {
    ADMIN("Quản trị viên", Set.of(
            Permission.READ, Permission.CREATE, Permission.UPDATE,
            Permission.DELETE, Permission.MANAGE_USERS,
            Permission.VIEW_REPORTS, Permission.EXPORT_DATA
    )),
    EDITOR("Biên tập viên", Set.of(
            Permission.READ, Permission.CREATE, Permission.UPDATE,
            Permission.VIEW_REPORTS
    )),
    VIEWER("Người xem", Set.of(
            Permission.READ
    )),
    REPORTER("Báo cáo viên", Set.of(
            Permission.READ, Permission.VIEW_REPORTS, Permission.EXPORT_DATA
    ));

    private final String description;
    private final Set<Permission> permissions;

    Role(String description, Set<Permission> permissions) {
        this.description = description;
        this.permissions = permissions;
    }

    public String getDescription() { return description; }

    public Set<Permission> getPermissions() {
        return Collections.unmodifiableSet(permissions);
    }

    /** Kiểm tra role có quyền cụ thể không */
    public boolean hasPermission(Permission permission) {
        return permissions.contains(permission);
    }
}
