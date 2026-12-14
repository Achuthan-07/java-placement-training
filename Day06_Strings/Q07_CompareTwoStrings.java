import java.util.Scanner;

public class Q07_CompareTwoStrings {
    static boolean areEqual(String a, String b) {
        if (a.length() != b.length()) {
            return false;
        }
        for (int i = 0; i < a.length(); i++) {
            if (a.charAt(i) != b.charAt(i)) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first string: ");
        String s1 = sc.nextLine();
        System.out.print("Enter second string: ");
        String s2 = sc.nextLine();

        if (areEqual(s1, s2)) {
            System.out.println("Strings are exactly equal");
        } else if (s1.equalsIgnoreCase(s2)) {
            System.out.println("Strings are equal ignoring case");
        } else {
            System.out.println("Strings are not equal");
        }

        sc.close();
    }
}
