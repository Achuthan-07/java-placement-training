import java.util.Scanner;

public class Q23_CheckEqualMatrices {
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

        System.out.print("Enter rows and columns: ");
        int rows = sc.nextInt();
        int cols = sc.nextInt();

        System.out.println("Enter first matrix:");
        int[][] a = readMatrix(sc, rows, cols);
        System.out.println("Enter second matrix:");
        int[][] b = readMatrix(sc, rows, cols);

        boolean equal = true;
        for (int i = 0; i < rows && equal; i++) {
            for (int j = 0; j < cols; j++) {
                if (a[i][j] != b[i][j]) {
                    equal = false;
                    break;
                }
            }
        }

        System.out.println(equal ? "Matrices are equal" : "Matrices are not equal");

        sc.close();
    }
}
