import java.util.Scanner;

public class Q18_DigitCountCategory {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        int abs = Math.abs(n);

        if (abs <= 9) {
            System.out.println(n + " is a single-digit number");
        } else if (abs <= 99) {
            System.out.println(n + " is a two-digit number");
        } else if (abs <= 999) {
            System.out.println(n + " is a three-digit number");
        } else {
            System.out.println(n + " has more than three digits");
        }

        sc.close();
    }
}
