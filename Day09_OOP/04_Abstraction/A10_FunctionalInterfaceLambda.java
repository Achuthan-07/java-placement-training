public class A10_FunctionalInterfaceLambda {
    @FunctionalInterface
    interface Validator<T> {
        boolean test(T value);

        default Validator<T> and(Validator<T> other) {
            return val -> this.test(val) && other.test(val);
        }
    }

    public static void main(String[] args) {
        Validator<String> notEmpty = s -> s != null && !s.isBlank();
        Validator<String> minLen = s -> s.length() >= 6;
        Validator<String> passwordRule = notEmpty.and(minLen);

        System.out.println("abc valid? " + passwordRule.test("abc"));
        System.out.println("java2026 valid? " + passwordRule.test("java2026"));
    }
}
