package creational.abstract_factory;

/** Concrete Product - TextField giao diện tối */
public class DarkTextField implements TextField {
    @Override
    public void render() {
        System.out.println("  [📝 Dark TextField] Nền xám đậm, viền xanh, placeholder trắng");
    }

    @Override
    public void setText(String text) {
        System.out.println("  [📝 Dark TextField] Nhập: " + text);
    }
}
