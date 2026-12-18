public class P10_InstanceofPatternDowncasting {
    static class Shape {
        String name() {
            return "Shape";
        }
    }

    static class Circle extends Shape {
        double radius = 5.0;

        double circumference() {
            return 2 * Math.PI * radius;
        }
    }

    static class Square extends Shape {
        double side = 4.0;
    }

    public static void main(String[] args) {
        Shape[] shapes = {new Circle(), new Square()};
        for (Shape s : shapes) {
            if (s instanceof Circle c) {
                System.out.printf("Circle circumference: %.2f%n", c.circumference());
            } else if (s instanceof Square sq) {
                System.out.println("Square perimeter: " + (4 * sq.side));
            }
        }
    }
}
