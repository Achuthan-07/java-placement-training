import java.util.Scanner;

public class Q07_CountPosNegZero {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size N: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        int pos = 0, neg = 0, zero = 0;
        System.out.print("Enter " + n + " elements: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
            if (arr[i] > 0) {
                pos++;
            } else if (arr[i] < 0) {
                neg++;
            } else {
                zero++;
            }
        }

        System.out.println("Positive: " + pos + ", Negative: " + neg + ", Zero: " + zero);

        sc.close();
    }
}
