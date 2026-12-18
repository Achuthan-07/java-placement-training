public class I10_FinalClassAndMethod {
    static class SecurityPolicy {
        public final boolean verifyToken(String token) {
            return token != null && token.startsWith("SEC-");
        }
    }

    static final class ImmutableConstants {
        static final String APP_VERSION = "2.0.1";
    }

    static class CustomService extends SecurityPolicy {
        void process(String token) {
            System.out.println("Token valid (" + ImmutableConstants.APP_VERSION + "): " + verifyToken(token));
        }
    }

    public static void main(String[] args) {
        CustomService service = new CustomService();
        service.process("SEC-9981");
        service.process("BAD-0001");
    }
}
