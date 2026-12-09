import java.util.Scanner;

public class Q05_NthFibonacci {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter N (1-based position): ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Enter a positive position");
        } else if (n == 1) {
            System.out.println("Fibonacci term 1: 0");
        } else {
            long a = 0, b = 1;
            for (int i = 3; i <= n; i++) {
                long next = a + b;
                a = b;
                b = next;
            }
            System.out.println("Fibonacci term " + n + ": " + b);
        }

        sc.close();
    }
}
