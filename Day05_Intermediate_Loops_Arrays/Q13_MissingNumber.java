import java.util.Scanner;

public class Q13_MissingNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter N (numbers are 1..N with one missing): ");
        int n = sc.nextInt();
        int[] arr = new int[n - 1];

        long actualSum = 0;
        System.out.print("Enter " + (n - 1) + " elements: ");
        for (int i = 0; i < n - 1; i++) {
            arr[i] = sc.nextInt();
            actualSum += arr[i];
        }

        long expectedSum = (long) n * (n + 1) / 2;
        System.out.println("Missing number: " + (expectedSum - actualSum));

        sc.close();
    }
}
