import java.util.LinkedHashSet;
import java.util.Scanner;
import java.util.Set;

public class Q21_UnionOfTwoArrays {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Set<Integer> union = new LinkedHashSet<>();

        System.out.print("Enter size of first array: ");
        int n1 = sc.nextInt();
        System.out.print("Enter " + n1 + " elements: ");
        for (int i = 0; i < n1; i++) {
            union.add(sc.nextInt());
        }

        System.out.print("Enter size of second array: ");
        int n2 = sc.nextInt();
        System.out.print("Enter " + n2 + " elements: ");
        for (int i = 0; i < n2; i++) {
            union.add(sc.nextInt());
        }

        System.out.println("Union: " + union);

        sc.close();
    }
}
