public class A03_AbstractAppliance {
    static abstract class Appliance {
        protected final String brand;

        Appliance(String brand) {
            this.brand = brand;
        }

        abstract void turnOn();

        abstract void turnOff();
    }

    static class Fan extends Appliance {
        Fan(String brand) {
            super(brand);
        }

        @Override
        void turnOn() {
            System.out.println(brand + " Fan spinning");
        }

        @Override
        void turnOff() {
            System.out.println(brand + " Fan stopped");
        }
    }

    static class AirConditioner extends Appliance {
        AirConditioner(String brand) {
            super(brand);
        }

        @Override
        void turnOn() {
            System.out.println(brand + " AC cooling at 22C");
        }

        @Override
        void turnOff() {
            System.out.println(brand + " AC powered off");
        }
    }

    public static void main(String[] args) {
        Appliance fan = new Fan("Usha");
        Appliance ac = new AirConditioner("Daikin");
        fan.turnOn();
        ac.turnOn();
        fan.turnOff();
        ac.turnOff();
    }
}
