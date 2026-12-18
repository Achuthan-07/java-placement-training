public class E09_DateValidation {
    static class CustomDate {
        private int day;
        private int month;
        private int year;

        public CustomDate(int day, int month, int year) {
            if (!isValid(day, month, year)) {
                throw new IllegalArgumentException("Invalid date: " + day + "/" + month + "/" + year);
            }
            this.day = day;
            this.month = month;
            this.year = year;
        }

        private static boolean isLeap(int y) {
            return (y % 4 == 0 && y % 100 != 0) || (y % 400 == 0);
        }

        private static boolean isValid(int d, int m, int y) {
            if (y <= 0 || m < 1 || m > 12 || d < 1) {
                return false;
            }
            int[] days = {0, 31, isLeap(y) ? 29 : 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
            return d <= days[m];
        }

        @Override
        public String toString() {
            return String.format("%02d/%02d/%04d", day, month, year);
        }
    }

    public static void main(String[] args) {
        CustomDate validDate = new CustomDate(29, 2, 2024);
        System.out.println("Valid date: " + validDate);
        try {
            new CustomDate(29, 2, 2023);
        } catch (IllegalArgumentException ex) {
            System.out.println("Caught: " + ex.getMessage());
        }
    }
}
