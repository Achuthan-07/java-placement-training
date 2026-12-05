import java.util.Scanner;

public class Q04_StrongNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println(n + " is not a Strong number");
        } else {
            int temp = n;
            long sum = 0;

            while (temp != 0) {
                int rem = temp % 10;
                long fact = 1;
                for (int i = 1; i <= rem; i++) {
                    fact *= i;
                }
                sum += fact;
                temp /= 10;
            }

            if (sum == n) {
                System.out.println(n + " is a Strong number");
            } else {
                System.out.println(n + " is not a Strong number");
            }
        }

        sc.close();
    }
}
