import java.util.List;

public class P15_ParkingLotPolymorphicVehicles {
    static abstract class Vehicle {
        protected final String plate;

        Vehicle(String plate) {
            this.plate = plate;
        }

        abstract int requiredSpots();

        abstract double hourlyRate();

        double calculateFee(int hours) {
            return Math.max(1, hours) * hourlyRate();
        }
    }

    static class Bike extends Vehicle {
        Bike(String plate) {
            super(plate);
        }

        @Override
        int requiredSpots() {
            return 1;
        }

        @Override
        double hourlyRate() {
            return 20.0;
        }
    }

    static class Car extends Vehicle {
        Car(String plate) {
            super(plate);
        }

        @Override
        int requiredSpots() {
            return 2;
        }

        @Override
        double hourlyRate() {
            return 50.0;
        }
    }

    static class Truck extends Vehicle {
        Truck(String plate) {
            super(plate);
        }

        @Override
        int requiredSpots() {
            return 4;
        }

        @Override
        double hourlyRate() {
            return 120.0;
        }
    }

    public static void main(String[] args) {
        List<Vehicle> parked = List.of(new Bike("TN01-1111"), new Car("TN09-2222"), new Truck("TN10-3333"));
        for (Vehicle v : parked) {
            System.out.printf("%s (%s): spots=%d, 3h fee=Rs.%.2f%n",
                    v.getClass().getSimpleName(), v.plate, v.requiredSpots(), v.calculateFee(3));
        }
    }
}
