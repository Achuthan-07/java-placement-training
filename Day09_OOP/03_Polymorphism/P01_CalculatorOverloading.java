public class P01_CalculatorOverloading {
    static class Calculator {
        int add(int a, int b) {
            return a + b;
        }

        int add(int a, int b, int c) {
            return a + b + c;
        }

        double add(double a, double b) {
            return a + b;
        }
    }

    public static void main(String[] args) {
        Calculator calc = new Calculator();
        System.out.println("2 ints: " + calc.add(3, 5));
        System.out.println("3 ints: " + calc.add(3, 5, 7));
        System.out.println("2 doubles: " + calc.add(2.5, 4.5));
    }
}
