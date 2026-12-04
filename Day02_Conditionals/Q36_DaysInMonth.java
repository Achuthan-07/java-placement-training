import java.util.Scanner;

public class Q36_DaysInMonth {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter year and month (1-12): ");
        int year = sc.nextInt();
        int month = sc.nextInt();

        if (year <= 0 || month < 1 || month > 12) {
            System.out.println("Invalid year or month");
        } else {
            boolean isLeap = (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
            int days;
            switch (month) {
                case 1, 3, 5, 7, 8, 10, 12 -> days = 31;
                case 4, 6, 9, 11 -> days = 30;
                case 2 -> days = isLeap ? 29 : 28;
                default -> days = 0;
            }
            System.out.println("Valid combination. Number of days: " + days);
        }

        sc.close();
    }
}
