public class P08_StaticMethodHidingVsOverriding {
    static class Parent {
        static void staticGreet() {
            System.out.println("Parent staticGreet");
        }

        void instanceGreet() {
            System.out.println("Parent instanceGreet");
        }
    }

    static class Child extends Parent {
        static void staticGreet() {
            System.out.println("Child staticGreet");
        }

        @Override
        void instanceGreet() {
            System.out.println("Child instanceGreet");
        }
    }

    public static void main(String[] args) {
        Parent ref = new Child();
        ref.staticGreet();   // static method hiding: uses reference type (Parent)
        ref.instanceGreet(); // overriding: uses runtime type (Child)
    }
}
