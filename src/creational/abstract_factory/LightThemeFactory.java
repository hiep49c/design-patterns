package creational.abstract_factory;

/** Concrete Factory - Tạo bộ UI components cho Light Theme */
public class LightThemeFactory implements UIFactory {
    @Override
    public Button createButton() {
        return new LightButton();
    }

    @Override
    public TextField createTextField() {
        return new LightTextField();
    }
}
