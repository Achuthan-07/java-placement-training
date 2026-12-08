import java.util.Scanner;

public class Q10_CountFrequencyOfElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size N: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.print("Enter " + n + " elements: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter target element: ");
        int target = sc.nextInt();

        int count = 0;
        for (int val : arr) {
            if (val == target) {
                count++;
            }
        }

        System.out.println("Frequency of " + target + ": " + count);

        sc.close();
    }
}
