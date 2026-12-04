import java.util.Scanner;

public class Q08_LastDigitDivisibleBy3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        int lastDigit = Math.abs(n) % 10;
        if (lastDigit % 3 == 0) {
            System.out.println("Last digit (" + lastDigit + ") is divisible by 3");
        } else {
            System.out.println("Last digit (" + lastDigit + ") is not divisible by 3");
        }

        sc.close();
    }
}
