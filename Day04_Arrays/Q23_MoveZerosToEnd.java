import java.util.Arrays;
import java.util.Scanner;

public class Q23_MoveZerosToEnd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size N: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.print("Enter " + n + " elements: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int writeIdx = 0;
        for (int i = 0; i < n; i++) {
            if (arr[i] != 0) {
                int temp = arr[writeIdx];
                arr[writeIdx] = arr[i];
                arr[i] = temp;
                writeIdx++;
            }
        }

        System.out.println("After moving zeros to end: " + Arrays.toString(arr));

        sc.close();
    }
}
