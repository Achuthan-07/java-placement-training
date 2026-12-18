public class A04_MultipleInterfacesDuck {
    interface Swimmable {
        void swim();
    }

    interface Flyable {
        void fly();
    }

    static class Duck implements Swimmable, Flyable {
        @Override
        public void swim() {
            System.out.println("Duck swims on the pond");
        }

        @Override
        public void fly() {
            System.out.println("Duck flies over the lake");
        }
    }

    public static void main(String[] args) {
        Duck duck = new Duck();
        duck.swim();
        duck.fly();
    }
}
