package creational.abstract_factory;

/** Concrete Product - Button giao diện sáng */
public class LightButton implements Button {
    @Override
    public void render() {
        System.out.println("  [🔲 Light Button] Nền trắng, chữ đen, viền xám");
    }

    @Override
    public void onClick() {
        System.out.println("  [🔲 Light Button] Click → hiệu ứng ripple xám nhạt");
    }
}
