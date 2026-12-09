import java.util.LinkedHashSet;
import java.util.Scanner;
import java.util.Set;

public class Q20_IntersectionOfTwoArrays {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of first array: ");
        int n1 = sc.nextInt();
        Set<Integer> set1 = new LinkedHashSet<>();
        System.out.print("Enter " + n1 + " elements: ");
        for (int i = 0; i < n1; i++) {
            set1.add(sc.nextInt());
        }

        System.out.print("Enter size of second array: ");
        int n2 = sc.nextInt();
        Set<Integer> intersection = new LinkedHashSet<>();
        System.out.print("Enter " + n2 + " elements: ");
        for (int i = 0; i < n2; i++) {
            int val = sc.nextInt();
            if (set1.contains(val)) {
                intersection.add(val);
            }
        }

        System.out.println("Intersection: " + intersection);

        sc.close();
    }
}
