import java.util.Scanner;

public class Q24_RemoveDuplicatesSorted {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size N: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.print("Enter " + n + " sorted elements: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        if (n == 0) {
            System.out.println("Array is empty");
        } else {
            int writeIdx = 1;
            for (int i = 1; i < n; i++) {
                if (arr[i] != arr[i - 1]) {
                    arr[writeIdx++] = arr[i];
                }
            }

            System.out.print("Unique sorted elements: ");
            for (int i = 0; i < writeIdx; i++) {
                System.out.print(arr[i] + (i < writeIdx - 1 ? " " : ""));
            }
            System.out.println();
        }

        sc.close();
    }
}
