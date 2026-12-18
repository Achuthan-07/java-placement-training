public class A01_AbstractShape {
    static abstract class Shape {
        abstract double area();

        void display(String name) {
            System.out.printf("%s area: %.2f%n", name, area());
        }
    }

    static class Circle extends Shape {
        private final double radius;

        Circle(double radius) {
            this.radius = radius;
        }

        @Override
        double area() {
            return Math.PI * radius * radius;
        }
    }

    static class Triangle extends Shape {
        private final double base, height;

        Triangle(double base, double height) {
            this.base = base;
            this.height = height;
        }

        @Override
        double area() {
            return 0.5 * base * height;
        }
    }

    public static void main(String[] args) {
        new Circle(5).display("Circle");
        new Triangle(8, 4).display("Triangle");
    }
}
