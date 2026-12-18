public class E07_ProductInventory {
    static class Product {
        private final String sku;
        private int quantity;
        private double unitPrice;

        public Product(String sku, int quantity, double unitPrice) {
            this.sku = sku;
            this.quantity = Math.max(0, quantity);
            this.unitPrice = Math.max(0, unitPrice);
        }

        public void restock(int units) {
            if (units > 0) {
                quantity += units;
            }
        }

        public boolean sell(int units) {
            if (units <= 0 || units > quantity) {
                return false;
            }
            quantity -= units;
            return true;
        }

        public double inventoryValue() {
            return quantity * unitPrice;
        }

        public int getQuantity() {
            return quantity;
        }
    }

    public static void main(String[] args) {
        Product item = new Product("LAP-01", 10, 45000);
        System.out.println("Sell 15: " + item.sell(15));
        System.out.println("Sell 4: " + item.sell(4));
        item.restock(2);
        System.out.printf("Remaining qty for %s: %d, Value: %.2f%n", item.sku, item.getQuantity(), item.inventoryValue());
    }
}
