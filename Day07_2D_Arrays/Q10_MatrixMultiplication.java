import java.util.Scanner;

public class Q10_MatrixMultiplication {
    static int[][] readMatrix(Scanner sc, int rows, int cols) {
        int[][] m = new int[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                m[i][j] = sc.nextInt();
            }
        }
        return m;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter rows and cols of matrix A: ");
        int r1 = sc.nextInt();
        int c1 = sc.nextInt();
        System.out.print("Enter rows and cols of matrix B: ");
        int r2 = sc.nextInt();
        int c2 = sc.nextInt();

        if (c1 != r2) {
            System.out.println("Matrix multiplication not possible (c1 != r2)");
        } else {
            System.out.println("Enter matrix A:");
            int[][] a = readMatrix(sc, r1, c1);
            System.out.println("Enter matrix B:");
            int[][] b = readMatrix(sc, r2, c2);

            int[][] product = new int[r1][c2];
            for (int i = 0; i < r1; i++) {
                for (int j = 0; j < c2; j++) {
                    for (int k = 0; k < c1; k++) {
                        product[i][j] += a[i][k] * b[k][j];
                    }
                }
            }

            System.out.println("Product matrix:");
            for (int i = 0; i < r1; i++) {
                for (int j = 0; j < c2; j++) {
                    System.out.print(product[i][j] + (j < c2 - 1 ? " " : ""));
                }
                System.out.println();
            }
        }

        sc.close();
    }
}
