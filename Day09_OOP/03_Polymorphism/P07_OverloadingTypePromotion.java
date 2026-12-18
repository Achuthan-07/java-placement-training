public class P07_OverloadingTypePromotion {
    static class OverloadResolver {
        void show(int x) {
            System.out.println("Exact int match: " + x);
        }

        void show(long x) {
            System.out.println("Widened to long: " + x);
        }

        void show(double x) {
            System.out.println("Widened to double: " + x);
        }
    }

    public static void main(String[] args) {
        OverloadResolver r = new OverloadResolver();
        byte b = 10;
        r.show(b);     // promotes byte -> int (nearest widening)
        r.show(100L);  // exact long
        r.show(3.5f);  // promotes float -> double
    }
}
