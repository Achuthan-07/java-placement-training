public class E02_RectangleEncapsulation {
    static class Rectangle {
        private double length;
        private double width;

        public void setDimensions(double length, double width) {
            if (length > 0 && width > 0) {
                this.length = length;
                this.width = width;
            }
        }

        public double area() {
            return length * width;
        }

        public double perimeter() {
            return 2 * (length + width);
        }
    }

    public static void main(String[] args) {
        Rectangle r = new Rectangle();
        r.setDimensions(8.0, 5.0);
        System.out.println("Area: " + r.area() + ", Perimeter: " + r.perimeter());
    }
}
