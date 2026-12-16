import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Q01_IsomorphicStrings {
    static boolean isIsomorphic(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }
        Map<Character, Character> sToT = new HashMap<>();
        Map<Character, Character> tToS = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            char a = s.charAt(i);
            char b = t.charAt(i);
            if (sToT.containsKey(a) && sToT.get(a) != b) {
                return false;
            }
            if (tToS.containsKey(b) && tToS.get(b) != a) {
                return false;
            }
            sToT.put(a, b);
            tToS.put(b, a);
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first string: ");
        String s = sc.nextLine();
        System.out.print("Enter second string: ");
        String t = sc.nextLine();

        System.out.println(isIsomorphic(s, t) ? "Isomorphic" : "Not isomorphic");

        sc.close();
    }
}
