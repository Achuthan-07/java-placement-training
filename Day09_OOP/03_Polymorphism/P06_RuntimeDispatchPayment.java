public class P06_RuntimeDispatchPayment {
    static class Payment {
        void pay(double amount) {
            System.out.println("Processing generic payment of Rs." + amount);
        }
    }

    static class CardPayment extends Payment {
        @Override
        void pay(double amount) {
            System.out.println("Paid Rs." + amount + " via Credit Card");
        }
    }

    static class UpiPayment extends Payment {
        @Override
        void pay(double amount) {
            System.out.println("Paid Rs." + amount + " via UPI");
        }
    }

    static class CashPayment extends Payment {
        @Override
        void pay(double amount) {
            System.out.println("Paid Rs." + amount + " via Cash");
        }
    }

    public static void main(String[] args) {
        Payment[] payments = {new CardPayment(), new UpiPayment(), new CashPayment()};
        for (Payment p : payments) {
            p.pay(999.0);
        }
    }
}
