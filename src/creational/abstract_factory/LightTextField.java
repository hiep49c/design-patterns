package creational.abstract_factory;

/** Concrete Product - TextField giao diện sáng */
public class LightTextField implements TextField {
    @Override
    public void render() {
        System.out.println("  [📝 Light TextField] Nền trắng, viền xám, placeholder đen");
    }

    @Override
    public void setText(String text) {
        System.out.println("  [📝 Light TextField] Nhập: " + text);
    }
}
