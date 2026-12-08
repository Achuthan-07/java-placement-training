import java.util.Arrays;
import java.util.Scanner;

public class Q11_CopyArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size N: ");
        int n = sc.nextInt();
        int[] source = new int[n];
        int[] copy = new int[n];

        System.out.print("Enter " + n + " elements: ");
        for (int i = 0; i < n; i++) {
            source[i] = sc.nextInt();
            copy[i] = source[i];
        }

        System.out.println("Copied array: " + Arrays.toString(copy));

        sc.close();
    }
}
