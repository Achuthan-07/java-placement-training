import java.util.Scanner;

public class Q14_MaximumSubarraySum {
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

            long currentSum = arr[0];
            long maxSum = arr[0];
            for (int i = 1; i < n; i++) {
                currentSum = Math.max(arr[i], currentSum + arr[i]);
                maxSum = Math.max(maxSum, currentSum);
            }

            System.out.println("Maximum subarray sum: " + maxSum);
        }

        sc.close();
    }
}
