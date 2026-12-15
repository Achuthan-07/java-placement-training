import java.util.Scanner;

public class Q02_SumOfAllElements {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter rows and columns: ");
        int rows = sc.nextInt();
        int cols = sc.nextInt();

        if (rows <= 0 || cols <= 0) {
            System.out.println("Matrix is empty");
        } else {
            long sum = 0;
            System.out.println("Enter matrix elements:");
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {
                    sum += sc.nextInt();
                }
            }
            double avg = (double) sum / (rows * cols);
            System.out.printf("Sum: %d, Average: %.2f%n", sum, avg);
        }

        sc.close();
    }
}
