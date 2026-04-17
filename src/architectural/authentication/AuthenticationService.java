package architectural.authentication;

import java.util.HashMap;
import java.util.Map;

/**
 * Dịch vụ xác thực người dùng
 *
 * Quy trình:
 * 1. Client gửi username + password
 * 2. Server kiểm tra credentials
 * 3. Nếu đúng → tạo JWT token và trả về
 * 4. Client dùng token cho các request tiếp theo
 */
public class AuthenticationService {

    private final JwtTokenService jwtService;

    // Giả lập database users (trong thực tế password phải được hash bằng BCrypt)
    private final Map<String, UserRecord> userDatabase = new HashMap<>();

    public AuthenticationService(JwtTokenService jwtService) {
        this.jwtService = jwtService;

        // Seed data
        userDatabase.put("admin", new UserRecord("U001", "admin", "admin123", "ADMIN"));
        userDatabase.put("editor", new UserRecord("U002", "editor", "editor123", "EDITOR"));
        userDatabase.put("user1", new UserRecord("U003", "user1", "user123", "USER"));
    }

    /**
     * Đăng nhập - xác thực credentials và trả về JWT token
     */
    public String login(String username, String password) {
        System.out.println("\n[Auth] Đăng nhập: " + username);

        // Bước 1: Tìm user trong database
        UserRecord user = userDatabase.get(username);
        if (user == null) {
            System.out.println("[Auth] ✗ Không tìm thấy user: " + username);
            return null;
        }

        // Bước 2: Kiểm tra password (thực tế dùng BCrypt.checkpw())
        if (!user.password().equals(password)) {
            System.out.println("[Auth] ✗ Sai mật khẩu cho user: " + username);
            return null;
        }

        // Bước 3: Tạo JWT token
        System.out.println("[Auth] ✓ Xác thực thành công!");
        return jwtService.generateToken(user.id(), user.username(), user.role());
    }

    /**
     * Xác thực request bằng JWT token
     * Được gọi ở mỗi API request (thường qua Filter/Interceptor)
     */
    public Map<String, String> authenticateRequest(String token) {
        System.out.println("\n[Auth] Xác thực request bằng token...");
        if (token == null || token.isEmpty()) {
            System.out.println("[Auth] ✗ Không có token!");
            return null;
        }
        return jwtService.verifyToken(token);
    }

    /** Record lưu thông tin user */
    record UserRecord(String id, String username, String password, String role) {}
}
