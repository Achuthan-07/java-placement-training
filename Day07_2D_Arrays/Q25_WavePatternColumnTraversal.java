import java.util.Scanner;

public class Q25_WavePatternColumnTraversal {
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

        System.out.print("Column wave traversal: ");
        boolean first = true;
        for (int j = 0; j < cols; j++) {
            if (j % 2 == 0) {
                for (int i = 0; i < rows; i++) {
                    System.out.print((first ? "" : " ") + matrix[i][j]);
                    first = false;
                }
            } else {
                for (int i = rows - 1; i >= 0; i--) {
                    System.out.print((first ? "" : " ") + matrix[i][j]);
                    first = false;
                }
            }
        }
        System.out.println();

        sc.close();
    }
}
