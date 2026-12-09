import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Q15_LeadersInArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size N: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.print("Enter " + n + " elements: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        if (n > 0) {
            ArrayList<Integer> leaders = new ArrayList<>();
            int maxFromRight = arr[n - 1];
            leaders.add(maxFromRight);

            for (int i = n - 2; i >= 0; i--) {
                if (arr[i] >= maxFromRight) {
                    maxFromRight = arr[i];
                    leaders.add(arr[i]);
                }
            }

            Collections.reverse(leaders);
            System.out.println("Leaders in array: " + leaders);
        } else {
            System.out.println("Array is empty");
        }

        sc.close();
    }
}
