import java.util.Scanner;

public class Q09_HollowDiamondPattern {
    static void printRow(int n, int row) {
        for (int s = 1; s <= n - row; s++) {
            System.out.print(" ");
        }
        for (int j = 1; j <= 2 * row - 1; j++) {
            if (j == 1 || j == 2 * row - 1) {
                System.out.print("*");
            } else {
                System.out.print(" ");
            }
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter half-height N: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            printRow(n, i);
        }
        for (int i = n - 1; i >= 1; i--) {
            printRow(n, i);
        }

        sc.close();
    }
}
