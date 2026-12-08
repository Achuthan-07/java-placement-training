import java.util.Scanner;

public class Q14_SecondSmallestElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size N: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.print("Enter " + n + " elements: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        Integer smallest = null;
        Integer secondSmallest = null;
        for (int val : arr) {
            if (smallest == null || val < smallest) {
                if (smallest != null && val != smallest) {
                    secondSmallest = smallest;
                }
                smallest = val;
            } else if (val != smallest && (secondSmallest == null || val < secondSmallest)) {
                secondSmallest = val;
            }
        }

        if (secondSmallest == null) {
            System.out.println("No second smallest distinct element");
        } else {
            System.out.println("Second smallest element: " + secondSmallest);
        }

        sc.close();
    }
}
