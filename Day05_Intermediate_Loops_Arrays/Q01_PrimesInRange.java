import java.util.Scanner;

public class Q01_PrimesInRange {
    static boolean isPrime(int num) {
        if (num <= 1) {
            return false;
        }
        for (int i = 2; i * i <= num; i++) {
            if (num % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter range (L and R): ");
        int left = sc.nextInt();
        int right = sc.nextInt();

        System.out.print("Primes: ");
        boolean any = false;
        for (int num = left; num <= right; num++) {
            if (isPrime(num)) {
                System.out.print((any ? " " : "") + num);
                any = true;
            }
        }
        if (!any) {
            System.out.print("None");
        }
        System.out.println();

        sc.close();
    }
}
