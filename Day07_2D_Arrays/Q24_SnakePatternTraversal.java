import java.util.Scanner;

public class Q24_SnakePatternTraversal {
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

        System.out.print("Snake traversal: ");
        boolean first = true;
        for (int i = 0; i < rows; i++) {
            if (i % 2 == 0) {
                for (int j = 0; j < cols; j++) {
                    System.out.print((first ? "" : " ") + matrix[i][j]);
                    first = false;
                }
            } else {
                for (int j = cols - 1; j >= 0; j--) {
                    System.out.print((first ? "" : " ") + matrix[i][j]);
                    first = false;
                }
            }
        }
        System.out.println();

        sc.close();
    }
}
