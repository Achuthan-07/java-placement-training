import java.util.Scanner;

public class Q03_SumAndAverageOfArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size N: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Array must have at least 1 element");
        } else {
            int[] arr = new int[n];
            long sum = 0;

            System.out.print("Enter " + n + " elements: ");
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
                sum += arr[i];
            }

            double avg = (double) sum / n;
            System.out.printf("Sum: %d, Average: %.2f%n", sum, avg);
        }

        sc.close();
    }
}
