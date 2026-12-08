import java.util.Scanner;

public class Q02_PrintArrayReverse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size N: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.print("Enter " + n + " elements: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Reversed output: ");
        for (int i = n - 1; i >= 0; i--) {
            System.out.print(arr[i] + (i > 0 ? " " : ""));
        }
        System.out.println();

        sc.close();
    }
}
