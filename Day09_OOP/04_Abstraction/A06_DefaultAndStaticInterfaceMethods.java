public class A06_DefaultAndStaticInterfaceMethods {
    interface Logger {
        void write(String level, String message);

        default void info(String message) {
            write("INFO", message);
        }

        static String formatTag(String service) {
            return "[" + service.toUpperCase() + "]";
        }
    }

    static class ConsoleLogger implements Logger {
        @Override
        public void write(String level, String message) {
            System.out.println(level + " - " + message);
        }
    }

    public static void main(String[] args) {
        Logger logger = new ConsoleLogger();
        logger.info(Logger.formatTag("auth") + " User logged in");
    }
}
