public class A05_InterfaceConstantsAndMethods {
    interface Taxable {
        double GST_RATE = 0.18; // implicitly public static final

        double calculateTax(double amount);
    }

    static class Electronics implements Taxable {
        @Override
        public double calculateTax(double amount) {
            return amount * GST_RATE;
        }
    }

    public static void main(String[] args) {
        Taxable item = new Electronics();
        double price = 20000;
        System.out.printf("Price: %.2f, GST (%.0f%%): %.2f%n",
                price, Taxable.GST_RATE * 100, item.calculateTax(price));
    }
}
