import java.util.Scanner;

public class Q13_IdentityMatrixCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size N of square matrix: ");
        int n = sc.nextInt();
        int[][] matrix = new int[n][n];

        boolean isIdentity = n > 0;
        System.out.println("Enter matrix elements:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                matrix[i][j] = sc.nextInt();
                if ((i == j && matrix[i][j] != 1) || (i != j && matrix[i][j] != 0)) {
                    isIdentity = false;
                }
            }
        }

        System.out.println(isIdentity ? "Identity matrix" : "Not an identity matrix");

        sc.close();
    }
}
