import java.util.Scanner;

public class Q15_SparseMatrixCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter rows and columns: ");
        int rows = sc.nextInt();
        int cols = sc.nextInt();

        int zeros = 0;
        int total = rows * cols;
        System.out.println("Enter matrix elements:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (sc.nextInt() == 0) {
                    zeros++;
                }
            }
        }

        System.out.println(zeros > total / 2 ? "Sparse matrix" : "Not a sparse matrix");

        sc.close();
    }
}
