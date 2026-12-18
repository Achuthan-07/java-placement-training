public class I09_ShapeHierarchyArea {
    static class Shape2D {
        double area() {
            return 0;
        }
    }

    static class Rectangle extends Shape2D {
        protected double length;
        protected double width;

        Rectangle(double length, double width) {
            this.length = length;
            this.width = width;
        }

        @Override
        double area() {
            return length * width;
        }
    }

    static class Square extends Rectangle {
        Square(double side) {
            super(side, side);
        }
    }

    public static void main(String[] args) {
        Shape2D r = new Rectangle(4, 6);
        Shape2D s = new Square(5);
        System.out.println("Rectangle area: " + r.area() + ", Square area: " + s.area());
    }
}
