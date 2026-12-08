import java.util.Arrays;
import java.util.Scanner;

public class Q17_ReplaceNegativesWithZero {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size N: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.print("Enter " + n + " elements: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
            if (arr[i] < 0) {
                arr[i] = 0;
            }
        }

        System.out.println("Updated array: " + Arrays.toString(arr));

        sc.close();
    }
}
