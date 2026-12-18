public class A11_AbstractFactoryUi {
    interface Button {
        void render();
    }

    interface Checkbox {
        void render();
    }

    interface UiFactory {
        Button createButton();

        Checkbox createCheckbox();
    }

    static class LightButton implements Button {
        @Override
        public void render() {
            System.out.println("Rendering Light Button");
        }
    }

    static class LightCheckbox implements Checkbox {
        @Override
        public void render() {
            System.out.println("Rendering Light Checkbox");
        }
    }

    static class DarkButton implements Button {
        @Override
        public void render() {
            System.out.println("Rendering Dark Button");
        }
    }

    static class DarkCheckbox implements Checkbox {
        @Override
        public void render() {
            System.out.println("Rendering Dark Checkbox");
        }
    }

    static class LightThemeFactory implements UiFactory {
        @Override
        public Button createButton() {
            return new LightButton();
        }

        @Override
        public Checkbox createCheckbox() {
            return new LightCheckbox();
        }
    }

    static class DarkThemeFactory implements UiFactory {
        @Override
        public Button createButton() {
            return new DarkButton();
        }

        @Override
        public Checkbox createCheckbox() {
            return new DarkCheckbox();
        }
    }

    static void renderScreen(UiFactory factory) {
        factory.createButton().render();
        factory.createCheckbox().render();
    }

    public static void main(String[] args) {
        renderScreen(new LightThemeFactory());
        renderScreen(new DarkThemeFactory());
    }
}
