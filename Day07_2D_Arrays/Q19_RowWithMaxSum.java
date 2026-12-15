import java.util.Scanner;

public class Q19_RowWithMaxSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter rows and columns: ");
        int rows = sc.nextInt();
        int cols = sc.nextInt();

        if (rows <= 0 || cols <= 0) {
            System.out.println("Matrix is empty");
        } else {
            long maxSum = Long.MIN_VALUE;
            int maxRow = 0;

            System.out.println("Enter matrix elements:");
            for (int i = 0; i < rows; i++) {
                long rowSum = 0;
                for (int j = 0; j < cols; j++) {
                    rowSum += sc.nextInt();
                }
                if (rowSum > maxSum) {
                    maxSum = rowSum;
                    maxRow = i;
                }
            }
            System.out.println("Row " + maxRow + " has maximum sum: " + maxSum);
        }

        sc.close();
    }
}
