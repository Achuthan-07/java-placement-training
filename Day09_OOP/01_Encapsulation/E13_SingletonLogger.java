public class E13_SingletonLogger {
    static final class AppLogger {
        private static volatile AppLogger instance;
        private int logCount = 0;

        private AppLogger() {
        }

        public static AppLogger getInstance() {
            if (instance == null) {
                synchronized (AppLogger.class) {
                    if (instance == null) {
                        instance = new AppLogger();
                    }
                }
            }
            return instance;
        }

        public synchronized void log(String message) {
            logCount++;
            System.out.println("[LOG #" + logCount + "] " + message);
        }
    }

    public static void main(String[] args) {
        AppLogger l1 = AppLogger.getInstance();
        AppLogger l2 = AppLogger.getInstance();
        l1.log("Application started");
        l2.log("User authenticated");
        System.out.println("Same instance? " + (l1 == l2));
    }
}
