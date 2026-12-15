import java.util.Scanner;

public class Q30_SaddlePoint {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter rows and columns: ");
        int rows = sc.nextInt();
        int cols = sc.nextInt();
        int[][] matrix = new int[rows][cols];

        System.out.println("Enter matrix elements:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }

        boolean found = false;
        for (int i = 0; i < rows; i++) {
            int rowMin = matrix[i][0];
            for (int j = 1; j < cols; j++) {
                if (matrix[i][j] < rowMin) {
                    rowMin = matrix[i][j];
                }
            }

            for (int j = 0; j < cols; j++) {
                if (matrix[i][j] == rowMin) {
                    boolean isColMax = true;
                    for (int k = 0; k < rows; k++) {
                        if (matrix[k][j] > rowMin) {
                            isColMax = false;
                            break;
                        }
                    }
                    if (isColMax) {
                        System.out.println("Saddle point: " + rowMin + " at (" + i + ", " + j + ")");
                        found = true;
                    }
                }
            }
        }

        if (!found) {
            System.out.println("No saddle point found");
        }

        sc.close();
    }
}
