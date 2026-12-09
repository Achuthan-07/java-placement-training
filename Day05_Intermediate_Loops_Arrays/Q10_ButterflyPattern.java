import java.util.Scanner;

public class Q10_ButterflyPattern {
    static void printButterflyRow(int n, int row) {
        for (int j = 1; j <= row; j++) {
            System.out.print("*");
        }
        for (int s = 1; s <= 2 * (n - row); s++) {
            System.out.print(" ");
        }
        for (int j = 1; j <= row; j++) {
            System.out.print("*");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter half-height N: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            printButterflyRow(n, i);
        }
        for (int i = n; i >= 1; i--) {
            printButterflyRow(n, i);
        }

        sc.close();
    }
}
