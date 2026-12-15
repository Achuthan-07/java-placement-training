import java.util.Scanner;

public class Q04_RowWiseSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter rows and columns: ");
        int rows = sc.nextInt();
        int cols = sc.nextInt();
        int[][] matrix = new int[rows][cols];

        System.out.println("Enter matrix elements:");
        for (int i = 0; i < rows; i++) {
            long rowSum = 0;
            for (int j = 0; j < cols; j++) {
                matrix[i][j] = sc.nextInt();
                rowSum += matrix[i][j];
            }
            System.out.println("Row " + i + " sum: " + rowSum);
        }

        sc.close();
    }
}
