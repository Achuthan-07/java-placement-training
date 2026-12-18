public class I07_SuperFieldAndMethod {
    static class BaseConfig {
        int timeoutSeconds = 30;

        void printConfig() {
            System.out.println("Base timeout: " + timeoutSeconds + "s");
        }
    }

    static class ServiceConfig extends BaseConfig {
        int timeoutSeconds = 60;

        @Override
        void printConfig() {
            super.printConfig();
            System.out.println("Service timeout: " + timeoutSeconds + "s (base was " + super.timeoutSeconds + "s)");
        }
    }

    public static void main(String[] args) {
        ServiceConfig cfg = new ServiceConfig();
        cfg.printConfig();
    }
}
