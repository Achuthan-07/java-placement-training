public class P02_AreaOverloading {
    static class AreaCalculator {
        double area(double radius) {
            return Math.PI * radius * radius;
        }

        double area(double length, double width) {
            return length * width;
        }

        double area(double base, double height, boolean isTriangle) {
            return isTriangle ? 0.5 * base * height : base * height;
        }
    }

    public static void main(String[] args) {
        AreaCalculator calc = new AreaCalculator();
        System.out.printf("Circle: %.2f%n", calc.area(5));
        System.out.printf("Rectangle: %.2f%n", calc.area(4, 6));
        System.out.printf("Triangle: %.2f%n", calc.area(10, 5, true));
    }
}
