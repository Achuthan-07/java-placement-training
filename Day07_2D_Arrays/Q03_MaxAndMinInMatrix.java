import java.util.Scanner;

public class Q03_MaxAndMinInMatrix {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter rows and columns: ");
        int rows = sc.nextInt();
        int cols = sc.nextInt();

        if (rows <= 0 || cols <= 0) {
            System.out.println("Matrix is empty");
        } else {
            int max = Integer.MIN_VALUE;
            int min = Integer.MAX_VALUE;
            System.out.println("Enter matrix elements:");
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {
                    int val = sc.nextInt();
                    if (val > max) {
                        max = val;
                    }
                    if (val < min) {
                        min = val;
                    }
                }
            }
            System.out.println("Maximum: " + max + ", Minimum: " + min);
        }

        sc.close();
    }
}
