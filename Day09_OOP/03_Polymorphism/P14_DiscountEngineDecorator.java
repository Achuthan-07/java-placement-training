public class P14_DiscountEngineDecorator {
    interface PriceRule {
        double apply(double amount);
    }

    static class BasePrice implements PriceRule {
        @Override
        public double apply(double amount) {
            return amount;
        }
    }

    static class PercentageDiscount implements PriceRule {
        private final PriceRule wrapped;
        private final double percent;

        PercentageDiscount(PriceRule wrapped, double percent) {
            this.wrapped = wrapped;
            this.percent = percent;
        }

        @Override
        public double apply(double amount) {
            double prev = wrapped.apply(amount);
            return prev * (1.0 - percent / 100.0);
        }
    }

    static class FlatCoupon implements PriceRule {
        private final PriceRule wrapped;
        private final double couponValue;

        FlatCoupon(PriceRule wrapped, double couponValue) {
            this.wrapped = wrapped;
            this.couponValue = couponValue;
        }

        @Override
        public double apply(double amount) {
            return Math.max(0, wrapped.apply(amount) - couponValue);
        }
    }

    public static void main(String[] args) {
        PriceRule rule = new FlatCoupon(new PercentageDiscount(new BasePrice(), 20), 100);
        System.out.printf("Final price after 20%% off + Rs.100 coupon on 1000: Rs.%.2f%n", rule.apply(1000));
    }
}
