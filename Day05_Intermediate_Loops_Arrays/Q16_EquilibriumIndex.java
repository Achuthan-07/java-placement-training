import java.util.Scanner;

public class Q16_EquilibriumIndex {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size N: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        long totalSum = 0;
        System.out.print("Enter " + n + " elements: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
            totalSum += arr[i];
        }

        long leftSum = 0;
        int eqIndex = -1;
        for (int i = 0; i < n; i++) {
            long rightSum = totalSum - leftSum - arr[i];
            if (leftSum == rightSum) {
                eqIndex = i;
                break;
            }
            leftSum += arr[i];
        }

        if (eqIndex != -1) {
            System.out.println("Equilibrium index: " + eqIndex);
        } else {
            System.out.println("No equilibrium index found");
        }

        sc.close();
    }
}
