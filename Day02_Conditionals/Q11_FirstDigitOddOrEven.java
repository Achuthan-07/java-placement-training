import java.util.Scanner;

public class Q11_FirstDigitOddOrEven {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a 3-digit number: ");
        int n = Math.abs(sc.nextInt());

        int firstDigit = n / 100;
        if (firstDigit % 2 == 0) {
            System.out.println("First digit (" + firstDigit + ") is even");
        } else {
            System.out.println("First digit (" + firstDigit + ") is odd");
        }

        sc.close();
    }
}
