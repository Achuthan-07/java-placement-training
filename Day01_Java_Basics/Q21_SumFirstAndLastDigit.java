import java.util.Scanner;

public class Q21_SumFirstAndLastDigit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a 3-digit number: ");
        int n = Math.abs(sc.nextInt());

        int firstDigit = n / 100;
        int lastDigit = n % 10;
        System.out.println("Sum of first and last digit: " + (firstDigit + lastDigit));

        sc.close();
    }
}
