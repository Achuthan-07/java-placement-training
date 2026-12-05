import java.util.Scanner;

public class Q14_AutomorphicNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a non-negative integer: ");
        int n = sc.nextInt();

        if (n < 0) {
            System.out.println(n + " is not an Automorphic number");
        } else {
            long sq = (long) n * n;
            long temp = n;
            boolean matches = true;

            if (n == 0) {
                matches = true;
            } else {
                while (temp != 0) {
                    if (temp % 10 != sq % 10) {
                        matches = false;
                        break;
                    }
                    temp /= 10;
                    sq /= 10;
                }
            }

            if (matches) {
                System.out.println(n + " is an Automorphic number");
            } else {
                System.out.println(n + " is not an Automorphic number");
            }
        }

        sc.close();
    }
}
