package architectural.authentication;

import java.util.Map;

/**
 * DEMO - Minh họa Authentication Pattern (JWT)
 *
 * Chạy class này để thấy:
 * 1. Đăng nhập thành công → nhận JWT token
 * 2. Dùng token để truy cập API
 * 3. Token sai/giả mạo → bị từ chối
 * 4. Đăng nhập sai password → bị từ chối
 */
public class AuthenticationDemo {

    public static void main(String[] args) {
        System.out.println("=== AUTHENTICATION PATTERN DEMO (JWT) ===\n");

        JwtTokenService jwtService = new JwtTokenService();
        AuthenticationService authService = new AuthenticationService(jwtService);

        // -------------------------------------------------------
        // 1. Đăng nhập thành công
        // -------------------------------------------------------
        System.out.println("╔══ 1. Đăng nhập thành công ══╗");
        String token = authService.login("admin", "admin123");
        if (token != null) {
            System.out.println("  Token: " + token.substring(0, 50) + "...");
        }

        // -------------------------------------------------------
        // 2. Dùng token để truy cập API
        // -------------------------------------------------------
        System.out.println("\n╔══ 2. Truy cập API với token hợp lệ ══╗");
        Map<String, String> claims = authService.authenticateRequest(token);
        if (claims != null) {
            System.out.println("  User ID : " + claims.get("sub"));
            System.out.println("  Username: " + claims.get("username"));
            System.out.println("  Role    : " + claims.get("role"));
            System.out.println("  → Cho phép truy cập API!");
        }

        // -------------------------------------------------------
        // 3. Token giả mạo → bị từ chối
        // -------------------------------------------------------
        System.out.println("\n╔══ 3. Token giả mạo ══╗");
        String fakeToken = token.substring(0, token.length() - 5) + "XXXXX";
        Map<String, String> fakeClaims = authService.authenticateRequest(fakeToken);
        if (fakeClaims == null) {
            System.out.println("  → Truy cập bị TỪ CHỐI!");
        }

        // -------------------------------------------------------
        // 4. Đăng nhập sai password
        // -------------------------------------------------------
        System.out.println("\n╔══ 4. Đăng nhập sai password ══╗");
        String failedToken = authService.login("admin", "wrong_password");
        if (failedToken == null) {
            System.out.println("  → Đăng nhập THẤT BẠI!");
        }

        // -------------------------------------------------------
        // 5. Không có token
        // -------------------------------------------------------
        System.out.println("\n╔══ 5. Request không có token ══╗");
        Map<String, String> noClaims = authService.authenticateRequest(null);
        if (noClaims == null) {
            System.out.println("  → Truy cập bị TỪ CHỐI!");
        }
    }
}
