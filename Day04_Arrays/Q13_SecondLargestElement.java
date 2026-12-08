import java.util.Scanner;

public class Q13_SecondLargestElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size N: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.print("Enter " + n + " elements: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        Integer largest = null;
        Integer secondLargest = null;
        for (int val : arr) {
            if (largest == null || val > largest) {
                if (largest != null && val != largest) {
                    secondLargest = largest;
                }
                largest = val;
            } else if (val != largest && (secondLargest == null || val > secondLargest)) {
                secondLargest = val;
            }
        }

        if (secondLargest == null) {
            System.out.println("No second largest distinct element");
        } else {
            System.out.println("Second largest element: " + secondLargest);
        }

        sc.close();
    }
}
