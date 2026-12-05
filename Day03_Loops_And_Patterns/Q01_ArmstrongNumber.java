import java.util.Scanner;

public class Q01_ArmstrongNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        if (n < 0) {
            System.out.println(n + " is not an Armstrong number");
        } else {
            int digits = String.valueOf(n).length();
            int temp = n;
            int sum = 0;

            while (temp != 0) {
                int rem = temp % 10;
                sum += (int) Math.pow(rem, digits);
                temp /= 10;
            }

            if (sum == n) {
                System.out.println(n + " is an Armstrong number");
            } else {
                System.out.println(n + " is not an Armstrong number");
            }
        }

        sc.close();
    }
}
