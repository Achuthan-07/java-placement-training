public class I04_MultilevelDevice {
    static class Device {
        void powerOn() {
            System.out.println("Device powered on");
        }
    }

    static class Computer extends Device {
        void compute() {
            System.out.println("Computer processing data");
        }
    }

    static class Laptop extends Computer {
        void fold() {
            System.out.println("Laptop folded");
        }
    }

    public static void main(String[] args) {
        Laptop laptop = new Laptop();
        laptop.powerOn();
        laptop.compute();
        laptop.fold();
    }
}
