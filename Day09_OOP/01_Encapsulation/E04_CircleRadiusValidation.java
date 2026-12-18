public class E04_CircleRadiusValidation {
    static class Circle {
        private double radius = 1.0;

        public double getRadius() {
            return radius;
        }

        public void setRadius(double radius) {
            if (radius <= 0) {
                System.out.println("Invalid radius ignored: " + radius);
                return;
            }
            this.radius = radius;
        }

        public double area() {
            return Math.PI * radius * radius;
        }
    }

    public static void main(String[] args) {
        Circle c = new Circle();
        c.setRadius(-5);
        c.setRadius(7);
        System.out.printf("Radius: %.1f, Area: %.2f%n", c.getRadius(), c.area());
    }
}
