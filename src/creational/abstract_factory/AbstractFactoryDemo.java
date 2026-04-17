package creational.abstract_factory;

/**
 * DEMO - Minh họa Abstract Factory Pattern
 *
 * Chạy class này để thấy:
 * 1. Đổi theme chỉ cần đổi factory, KHÔNG sửa code render UI
 * 2. Tất cả components trong cùng theme luôn đồng bộ
 */
public class AbstractFactoryDemo {

    /**
     * Hàm render UI - KHÔNG biết đang dùng theme nào
     * Chỉ làm việc với interface UIFactory
     */
    static void renderUI(UIFactory factory) {
        Button button = factory.createButton();
        TextField textField = factory.createTextField();

        button.render();
        button.onClick();
        textField.render();
        textField.setText("Hello Design Patterns!");
    }

    public static void main(String[] args) {
        System.out.println("=== ABSTRACT FACTORY PATTERN DEMO ===\n");

        // Render với Light Theme
        System.out.println("--- Light Theme ---");
        UIFactory lightFactory = new LightThemeFactory();
        renderUI(lightFactory);

        // Render với Dark Theme - chỉ đổi factory, code renderUI() KHÔNG đổi
        System.out.println("\n--- Dark Theme ---");
        UIFactory darkFactory = new DarkThemeFactory();
        renderUI(darkFactory);
    }
}
