import java.util.Scanner;

public class Q18_BoundaryElements {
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

        System.out.println("Boundary matrix:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                boolean isBoundary = i == 0 || i == rows - 1 || j == 0 || j == cols - 1;
                System.out.print((isBoundary ? matrix[i][j] : " ") + (j < cols - 1 ? " " : ""));
            }
            System.out.println();
        }

        sc.close();
    }
}
