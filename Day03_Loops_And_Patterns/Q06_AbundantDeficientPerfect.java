import java.util.Scanner;

public class Q06_AbundantDeficientPerfect {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a positive number: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Please enter a positive integer");
        } else {
            int sum = 0;
            for (int i = 1; i <= n / 2; i++) {
                if (n % i == 0) {
                    sum += i;
                }
            }

            if (sum > n) {
                System.out.println(n + " is an Abundant number (sum of proper divisors = " + sum + ")");
            } else if (sum < n) {
                System.out.println(n + " is a Deficient number (sum of proper divisors = " + sum + ")");
            } else {
                System.out.println(n + " is a Perfect number (sum of proper divisors = " + sum + ")");
            }
        }

        sc.close();
    }
}
