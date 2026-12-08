import java.util.Scanner;

public class Q05_MinElementInArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size N: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Array is empty");
        } else {
            int[] arr = new int[n];
            System.out.print("Enter " + n + " elements: ");
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }

            int min = arr[0];
            for (int i = 1; i < n; i++) {
                if (arr[i] < min) {
                    min = arr[i];
                }
            }
            System.out.println("Minimum element: " + min);
        }

        sc.close();
    }
}
