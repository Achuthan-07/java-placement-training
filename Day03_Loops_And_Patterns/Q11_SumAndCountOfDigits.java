import java.util.Scanner;

public class Q11_SumAndCountOfDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = Math.abs(sc.nextInt());

        int count = (n == 0) ? 1 : 0;
        int sum = 0;
        int temp = n;

        while (temp != 0) {
            sum += temp % 10;
            count++;
            temp /= 10;
        }

        System.out.println("Digits count: " + count + ", Sum of digits: " + sum);

        sc.close();
    }
}
