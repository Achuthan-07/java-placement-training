public class A07_DiamondDefaultConflict {
    interface Left {
        default void greet() {
            System.out.println("Hello from Left interface");
        }
    }

    interface Right {
        default void greet() {
            System.out.println("Hello from Right interface");
        }
    }

    static class Hybrid implements Left, Right {
        @Override
        public void greet() {
            Left.super.greet();
            Right.super.greet();
            System.out.println("Resolved diamond conflict in Hybrid");
        }
    }

    public static void main(String[] args) {
        new Hybrid().greet();
    }
}
