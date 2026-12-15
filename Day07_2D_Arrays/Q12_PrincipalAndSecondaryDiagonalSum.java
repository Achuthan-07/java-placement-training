import java.util.Scanner;

public class Q12_PrincipalAndSecondaryDiagonalSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size N of square matrix: ");
        int n = sc.nextInt();
        int[][] matrix = new int[n][n];

        System.out.println("Enter matrix elements:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }

        long mainSum = 0, secSum = 0;
        for (int i = 0; i < n; i++) {
            mainSum += matrix[i][i];
            secSum += matrix[i][n - 1 - i];
        }

        System.out.println("Principal diagonal sum: " + mainSum + ", Secondary diagonal sum: " + secSum);

        sc.close();
    }
}
