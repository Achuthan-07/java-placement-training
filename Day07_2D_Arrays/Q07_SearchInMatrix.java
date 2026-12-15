import java.util.Scanner;

public class Q07_SearchInMatrix {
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

        System.out.print("Enter element to search: ");
        int key = sc.nextInt();

        int foundR = -1, foundC = -1;
        for (int i = 0; i < rows && foundR == -1; i++) {
            for (int j = 0; j < cols; j++) {
                if (matrix[i][j] == key) {
                    foundR = i;
                    foundC = j;
                    break;
                }
            }
        }

        if (foundR != -1) {
            System.out.println(key + " found at (" + foundR + ", " + foundC + ")");
        } else {
            System.out.println(key + " not found");
        }

        sc.close();
    }
}
