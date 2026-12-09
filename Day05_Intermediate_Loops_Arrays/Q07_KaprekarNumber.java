import java.util.Scanner;

public class Q07_KaprekarNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a positive integer: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println(n + " is not a Kaprekar number");
        } else if (n == 1) {
            System.out.println("1 is a Kaprekar number");
        } else {
            long sq = (long) n * n;
            boolean isKaprekar = false;
            long power = 10;

            while (power <= sq) {
                long right = sq % power;
                long left = sq / power;
                if (right > 0 && left + right == n) {
                    isKaprekar = true;
                    break;
                }
                power *= 10;
            }

            System.out.println(n + (isKaprekar ? " is a Kaprekar number" : " is not a Kaprekar number"));
        }

        sc.close();
    }
}
