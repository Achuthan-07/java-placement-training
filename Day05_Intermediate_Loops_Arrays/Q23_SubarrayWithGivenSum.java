import java.util.Scanner;

public class Q23_SubarrayWithGivenSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size N: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.print("Enter " + n + " non-negative elements: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter target sum: ");
        long target = sc.nextLong();

        int start = 0;
        long currentSum = 0;
        boolean found = false;

        for (int end = 0; end < n; end++) {
            currentSum += arr[end];
            while (currentSum > target && start < end) {
                currentSum -= arr[start];
                start++;
            }
            if (currentSum == target) {
                System.out.println("Subarray found from index " + start + " to " + end);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("No subarray found with sum " + target);
        }

        sc.close();
    }
}
