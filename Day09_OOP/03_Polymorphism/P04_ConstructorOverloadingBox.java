public class P04_ConstructorOverloadingBox {
    static class Box {
        private final double width, height, depth;

        Box() {
            this(1, 1, 1);
        }

        Box(double side) {
            this(side, side, side);
        }

        Box(double width, double height, double depth) {
            this.width = width;
            this.height = height;
            this.depth = depth;
        }

        double volume() {
            return width * height * depth;
        }
    }

    public static void main(String[] args) {
        System.out.println("Default box vol: " + new Box().volume());
        System.out.println("Cube(4) vol: " + new Box(4).volume());
        System.out.println("Box(2,3,5) vol: " + new Box(2, 3, 5).volume());
    }
}
