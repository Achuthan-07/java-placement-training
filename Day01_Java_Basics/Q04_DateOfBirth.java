import java.util.Scanner;

public class Q04_DateOfBirth {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter day, month, and year: ");
        int day = sc.nextInt();
        int month = sc.nextInt();
        int year = sc.nextInt();

        System.out.printf("%02d/%02d/%04d%n", day, month, year);

        sc.close();
    }
}
