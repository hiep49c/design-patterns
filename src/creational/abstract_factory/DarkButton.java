package creational.abstract_factory;

/** Concrete Product - Button giao diện tối */
public class DarkButton implements Button {
    @Override
    public void render() {
        System.out.println("  [⬛ Dark Button] Nền đen, chữ trắng, viền xanh neon");
    }

    @Override
    public void onClick() {
        System.out.println("  [⬛ Dark Button] Click → hiệu ứng glow xanh");
    }
}
