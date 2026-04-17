package architectural.cqrs;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * QUERY SERVICE - Xử lý đọc (tìm kiếm, hiển thị)
 *
 * Chịu trách nhiệm:
 * - Đọc từ read store (đã denormalized, tối ưu tốc độ)
 * - Tìm kiếm, lọc, sắp xếp
 * - KHÔNG có business logic, KHÔNG validate
 */
public class ProductQueryService {

    // Read Store (giả lập database đọc - đã denormalized)
    private final Map<String, ProductView> readStore = new HashMap<>();

    /** Cập nhật read store (được gọi từ Command Service) */
    public void updateView(ProductView view) {
        readStore.put(view.getId(), view);
    }

    /** Query: Lấy tất cả sản phẩm */
    public List<ProductView> getAllProducts() {
        return new ArrayList<>(readStore.values());
    }

    /** Query: Tìm theo tên */
    public List<ProductView> searchByName(String keyword) {
        return readStore.values().stream()
                .filter(v -> v.getName().toLowerCase().contains(keyword.toLowerCase()))
                .collect(Collectors.toList());
    }

    /** Query: Lấy theo ID */
    public ProductView getById(String id) {
        return readStore.get(id);
    }
}
