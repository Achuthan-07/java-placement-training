import java.util.Scanner;

public class Q12_LastDigitOddOrEven {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        int lastDigit = Math.abs(n) % 10;
        if (lastDigit % 2 == 0) {
            System.out.println("Last digit (" + lastDigit + ") is even");
        } else {
            System.out.println("Last digit (" + lastDigit + ") is odd");
        }

        sc.close();
    }
}
