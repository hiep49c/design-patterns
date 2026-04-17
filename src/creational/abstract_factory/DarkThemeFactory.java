package creational.abstract_factory;

/** Concrete Factory - Tạo bộ UI components cho Dark Theme */
public class DarkThemeFactory implements UIFactory {
    @Override
    public Button createButton() {
        return new DarkButton();
    }

    @Override
    public TextField createTextField() {
        return new DarkTextField();
    }
}
