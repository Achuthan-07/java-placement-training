import java.util.Scanner;

public class Q09_FibonacciSeries {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of terms N: ");
        int n = sc.nextInt();

        long a = 0, b = 1;
        for (int i = 1; i <= n; i++) {
            System.out.print(a + (i < n ? " " : ""));
            long next = a + b;
            a = b;
            b = next;
        }
        System.out.println();

        sc.close();
    }
}
