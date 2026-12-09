import java.util.Scanner;

public class Q02_PrimeFactors {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a positive integer (> 1): ");
        int n = sc.nextInt();

        if (n <= 1) {
            System.out.println("No prime factors");
        } else {
            System.out.print("Prime factors: ");
            boolean first = true;
            for (int i = 2; i * i <= n; i++) {
                while (n % i == 0) {
                    System.out.print((first ? "" : " ") + i);
                    first = false;
                    n /= i;
                }
            }
            if (n > 1) {
                System.out.print((first ? "" : " ") + n);
            }
            System.out.println();
        }

        sc.close();
    }
}
