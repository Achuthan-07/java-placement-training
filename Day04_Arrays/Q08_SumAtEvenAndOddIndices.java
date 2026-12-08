import java.util.Scanner;

public class Q08_SumAtEvenAndOddIndices {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size N: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        long evenIndexSum = 0, oddIndexSum = 0;
        System.out.print("Enter " + n + " elements: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
            if (i % 2 == 0) {
                evenIndexSum += arr[i];
            } else {
                oddIndexSum += arr[i];
            }
        }

        System.out.println("Even-index sum: " + evenIndexSum + ", Odd-index sum: " + oddIndexSum);

        sc.close();
    }
}
