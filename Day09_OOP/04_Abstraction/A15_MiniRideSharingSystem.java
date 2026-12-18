public class A15_MiniRideSharingSystem {
    interface FareCalculator {
        double calculateFare(double km);
    }

    static abstract class User {
        protected final String name;

        User(String name) {
            this.name = name;
        }
    }

    static class Rider extends User {
        Rider(String name) {
            super(name);
        }
    }

    static class Driver extends User {
        Driver(String name) {
            super(name);
        }
    }

    static class MiniCabFare implements FareCalculator {
        @Override
        public double calculateFare(double km) {
            return 40.0 + km * 12.0;
        }
    }

    static class SedanCabFare implements FareCalculator {
        @Override
        public double calculateFare(double km) {
            return 60.0 + km * 16.0;
        }
    }

    static class Ride {
        private final Rider rider;
        private final Driver driver;
        private final double distanceKm;
        private final FareCalculator fareCalculator;

        Ride(Rider rider, Driver driver, double distanceKm, FareCalculator fareCalculator) {
            this.rider = rider;
            this.driver = driver;
            this.distanceKm = distanceKm;
            this.fareCalculator = fareCalculator;
        }

        void printReceipt() {
            System.out.printf("Ride: %s -> Driver: %s | Distance: %.1f km | Fare: Rs.%.2f%n",
                    rider.name, driver.name, distanceKm, fareCalculator.calculateFare(distanceKm));
        }
    }

    public static void main(String[] args) {
        Rider r = new Rider("Achu");
        Driver d = new Driver("Suresh");
        new Ride(r, d, 8.5, new MiniCabFare()).printReceipt();
        new Ride(r, d, 8.5, new SedanCabFare()).printReceipt();
    }
}
