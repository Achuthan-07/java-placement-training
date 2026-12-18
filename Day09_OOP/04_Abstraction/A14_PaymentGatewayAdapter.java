public class A14_PaymentGatewayAdapter {
    interface PaymentProcessor {
        void pay(String orderId, double amountInInr);
    }

    // Incompatible legacy API (takes paise as int)
    static class LegacyBankApi {
        void transferPaise(String ref, int paise) {
            System.out.println("LegacyBank transferred " + paise + " paise for " + ref);
        }
    }

    // Modern third-party SDK with different method name
    static class ModernUpiSdk {
        void sendInstant(double inr, String txnRef) {
            System.out.printf("ModernUPI sent Rs.%.2f for %s%n", inr, txnRef);
        }
    }

    static class LegacyBankAdapter implements PaymentProcessor {
        private final LegacyBankApi api = new LegacyBankApi();

        @Override
        public void pay(String orderId, double amountInInr) {
            api.transferPaise(orderId, (int) Math.round(amountInInr * 100));
        }
    }

    static class ModernUpiAdapter implements PaymentProcessor {
        private final ModernUpiSdk sdk = new ModernUpiSdk();

        @Override
        public void pay(String orderId, double amountInInr) {
            sdk.sendInstant(amountInInr, orderId);
        }
    }

    public static void main(String[] args) {
        PaymentProcessor[] gateways = {new LegacyBankAdapter(), new ModernUpiAdapter()};
        for (PaymentProcessor gw : gateways) {
            gw.pay("ORD-77", 499.50);
        }
    }
}
