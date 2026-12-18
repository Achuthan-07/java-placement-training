public class I03_VehicleCarBike {
    static class Vehicle {
        protected final String brand;

        Vehicle(String brand) {
            this.brand = brand;
        }

        void start() {
            System.out.println(brand + " started");
        }
    }

    static class Car extends Vehicle {
        Car(String brand) {
            super(brand);
        }

        void openSunroof() {
            System.out.println(brand + " sunroof opened");
        }
    }

    static class Bike extends Vehicle {
        Bike(String brand) {
            super(brand);
        }

        void kickStart() {
            System.out.println(brand + " kick-started");
        }
    }

    public static void main(String[] args) {
        Car car = new Car("Honda");
        Bike bike = new Bike("Yamaha");
        car.start();
        car.openSunroof();
        bike.start();
        bike.kickStart();
    }
}
