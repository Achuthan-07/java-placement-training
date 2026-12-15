import java.util.Scanner;

public class Q28_SearchSortedMatrix {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter rows and columns: ");
        int rows = sc.nextInt();
        int cols = sc.nextInt();
        int[][] matrix = new int[rows][cols];

        System.out.println("Enter row & column sorted matrix:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }

        System.out.print("Enter target to search: ");
        int target = sc.nextInt();

        int r = 0, c = cols - 1;
        boolean found = false;
        while (r < rows && c >= 0) {
            if (matrix[r][c] == target) {
                System.out.println(target + " found at (" + r + ", " + c + ")");
                found = true;
                break;
            } else if (matrix[r][c] > target) {
                c--;
            } else {
                r++;
            }
        }

        if (!found) {
            System.out.println(target + " not found");
        }

        sc.close();
    }
}
