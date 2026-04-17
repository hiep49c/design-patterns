package architectural.authentication;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;

/**
 * AUTHENTICATION PATTERN - Dịch vụ JWT Token (giả lập)
 *
 * Trong thực tế sẽ dùng thư viện như jjwt hoặc nimbus-jose-jwt.
 * Ở đây giả lập để minh họa quy trình hoạt động của JWT.
 *
 * JWT gồm 3 phần: Header.Payload.Signature
 */
public class JwtTokenService {

    // Secret key để ký token (trong thực tế phải lưu an toàn, KHÔNG hardcode)
    private static final String SECRET_KEY = "my-super-secret-key-2024";
    private static final long TOKEN_EXPIRY_MS = 3600_000; // 1 giờ

    /**
     * Tạo JWT Token sau khi xác thực thành công
     *
     * @param userId   ID người dùng
     * @param username tên đăng nhập
     * @param role     vai trò (ADMIN, USER, EDITOR...)
     * @return JWT token string
     */
    public String generateToken(String userId, String username, String role) {
        // 1. Header
        String header = base64Encode("{\"alg\":\"HS256\",\"typ\":\"JWT\"}");

        // 2. Payload (claims)
        long now = System.currentTimeMillis();
        long exp = now + TOKEN_EXPIRY_MS;
        String payloadJson = String.format(
                "{\"sub\":\"%s\",\"username\":\"%s\",\"role\":\"%s\",\"iat\":%d,\"exp\":%d}",
                userId, username, role, now, exp
        );
        String payload = base64Encode(payloadJson);

        // 3. Signature = HMAC(header.payload, secret)
        String signature = sign(header + "." + payload);

        String token = header + "." + payload + "." + signature;
        System.out.println("[JWT] Token được tạo cho user: " + username);
        return token;
    }

    /**
     * Xác thực và giải mã JWT Token
     *
     * @param token JWT token cần verify
     * @return Map chứa thông tin user nếu hợp lệ, null nếu không hợp lệ
     */
    public Map<String, String> verifyToken(String token) {
        String[] parts = token.split("\\.");
        if (parts.length != 3) {
            System.out.println("[JWT] ✗ Token không hợp lệ: sai format");
            return null;
        }

        String header = parts[0];
        String payload = parts[1];
        String signature = parts[2];

        // 1. Verify signature
        String expectedSignature = sign(header + "." + payload);
        if (!signature.equals(expectedSignature)) {
            System.out.println("[JWT] ✗ Token không hợp lệ: chữ ký sai (bị giả mạo?)");
            return null;
        }

        // 2. Decode payload
        String payloadJson = base64Decode(payload);

        // 3. Kiểm tra hết hạn (giả lập parse JSON đơn giản)
        if (payloadJson.contains("\"exp\":")) {
            String expStr = payloadJson.split("\"exp\":")[1].split("[,}]")[0];
            long exp = Long.parseLong(expStr.trim());
            if (System.currentTimeMillis() > exp) {
                System.out.println("[JWT] ✗ Token đã hết hạn!");
                return null;
            }
        }

        // 4. Trích xuất thông tin
        Map<String, String> claims = new HashMap<>();
        claims.put("sub", extractClaim(payloadJson, "sub"));
        claims.put("username", extractClaim(payloadJson, "username"));
        claims.put("role", extractClaim(payloadJson, "role"));

        System.out.println("[JWT] ✓ Token hợp lệ cho user: " + claims.get("username"));
        return claims;
    }

    // ========================================================================
    // Helper methods
    // ========================================================================

    private String base64Encode(String input) {
        return Base64.getUrlEncoder().withoutPadding()
                .encodeToString(input.getBytes(StandardCharsets.UTF_8));
    }

    private String base64Decode(String input) {
        return new String(Base64.getUrlDecoder().decode(input), StandardCharsets.UTF_8);
    }

    /** Giả lập HMAC signature bằng SHA-256 */
    private String sign(String data) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            String toSign = data + SECRET_KEY;
            byte[] hash = digest.digest(toSign.getBytes(StandardCharsets.UTF_8));
            return Base64.getUrlEncoder().withoutPadding().encodeToString(hash);
        } catch (Exception e) {
            throw new RuntimeException("Signing failed", e);
        }
    }

    /** Trích xuất claim từ JSON (giả lập đơn giản) */
    private String extractClaim(String json, String key) {
        String search = "\"" + key + "\":\"";
        int start = json.indexOf(search);
        if (start == -1) return null;
        start += search.length();
        int end = json.indexOf("\"", start);
        return json.substring(start, end);
    }
}
