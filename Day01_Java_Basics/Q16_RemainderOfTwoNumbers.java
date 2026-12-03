import java.util.Scanner;

public class Q16_RemainderOfTwoNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter dividend and divisor: ");
        int a = sc.nextInt();
        int b = sc.nextInt();

        if (b == 0) {
            System.out.println("Cannot divide by zero.");
        } else {
            System.out.println("Remainder: " + (a % b));
        }

        sc.close();
    }
}
