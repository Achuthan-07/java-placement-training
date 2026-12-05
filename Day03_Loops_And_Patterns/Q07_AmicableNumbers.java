import java.util.Scanner;

public class Q07_AmicableNumbers {
    static int sumOfProperDivisors(int n) {
        if (n <= 1) {
            return 0;
        }
        int sum = 1;
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) {
                sum += i;
                int other = n / i;
                if (other != i) {
                    sum += other;
                }
            }
        }
        return sum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter two positive numbers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();

        if (a <= 0 || b <= 0 || a == b) {
            System.out.println(a + " and " + b + " are not Amicable numbers");
        } else if (sumOfProperDivisors(a) == b && sumOfProperDivisors(b) == a) {
            System.out.println(a + " and " + b + " are Amicable numbers");
        } else {
            System.out.println(a + " and " + b + " are not Amicable numbers");
        }

        sc.close();
    }
}
