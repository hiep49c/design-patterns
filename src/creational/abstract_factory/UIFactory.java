package creational.abstract_factory;

/**
 * ABSTRACT FACTORY - Interface tạo họ UI components
 *
 * Mỗi concrete factory sẽ tạo ra bộ components đồng bộ theo theme.
 * Client chỉ cần dùng interface này, không cần biết theme cụ thể.
 */
public interface UIFactory {
    Button createButton();
    TextField createTextField();
}
