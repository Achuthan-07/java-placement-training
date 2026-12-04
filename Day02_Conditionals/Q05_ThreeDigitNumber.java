import java.util.Scanner;

public class Q05_ThreeDigitNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        int abs = Math.abs(n);

        if (abs >= 100 && abs <= 999) {
            System.out.println(n + " is a 3-digit number");
        } else {
            System.out.println(n + " is not a 3-digit number");
        }

        sc.close();
    }
}
