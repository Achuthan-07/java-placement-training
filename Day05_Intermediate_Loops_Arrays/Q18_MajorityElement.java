import java.util.Scanner;

public class Q18_MajorityElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size N: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.print("Enter " + n + " elements: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int candidate = 0, votes = 0;
        for (int val : arr) {
            if (votes == 0) {
                candidate = val;
                votes = 1;
            } else if (val == candidate) {
                votes++;
            } else {
                votes--;
            }
        }

        int freq = 0;
        for (int val : arr) {
            if (val == candidate) {
                freq++;
            }
        }

        if (n > 0 && freq > n / 2) {
            System.out.println("Majority element: " + candidate);
        } else {
            System.out.println("No majority element");
        }

        sc.close();
    }
}
