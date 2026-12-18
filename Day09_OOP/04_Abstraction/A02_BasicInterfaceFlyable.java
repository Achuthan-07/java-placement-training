public class A02_BasicInterfaceFlyable {
    interface Flyable {
        void fly();
    }

    static class Bird implements Flyable {
        @Override
        public void fly() {
            System.out.println("Bird flaps wings to fly");
        }
    }

    static class Airplane implements Flyable {
        @Override
        public void fly() {
            System.out.println("Airplane uses jet engines to fly");
        }
    }

    public static void main(String[] args) {
        Flyable[] flyers = {new Bird(), new Airplane()};
        for (Flyable f : flyers) {
            f.fly();
        }
    }
}
