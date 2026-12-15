import java.util.Scanner;

public class Q20_MaxElementInEachRow {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter rows and columns: ");
        int rows = sc.nextInt();
        int cols = sc.nextInt();

        System.out.println("Enter matrix elements:");
        for (int i = 0; i < rows; i++) {
            int rowMax = Integer.MIN_VALUE;
            for (int j = 0; j < cols; j++) {
                int val = sc.nextInt();
                if (val > rowMax) {
                    rowMax = val;
                }
            }
            System.out.println("Row " + i + " max: " + rowMax);
        }

        sc.close();
    }
}
