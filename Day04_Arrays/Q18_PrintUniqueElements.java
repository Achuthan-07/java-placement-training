import java.util.Scanner;

public class Q18_PrintUniqueElements {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size N: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.print("Enter " + n + " elements: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Unique elements: ");
        boolean any = false;
        for (int i = 0; i < n; i++) {
            int count = 0;
            for (int j = 0; j < n; j++) {
                if (arr[i] == arr[j]) {
                    count++;
                }
            }
            if (count == 1) {
                System.out.print((any ? " " : "") + arr[i]);
                any = true;
            }
        }
        if (!any) {
            System.out.print("None");
        }
        System.out.println();

        sc.close();
    }
}
