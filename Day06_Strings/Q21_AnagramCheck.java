import java.util.Scanner;

public class Q21_AnagramCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first string: ");
        String s1 = sc.nextLine().replaceAll("\\s+", "").toLowerCase();
        System.out.print("Enter second string: ");
        String s2 = sc.nextLine().replaceAll("\\s+", "").toLowerCase();

        if (s1.length() != s2.length()) {
            System.out.println("Not anagrams");
        } else {
            int[] counts = new int[26];
            boolean valid = true;
            for (int i = 0; i < s1.length(); i++) {
                char c1 = s1.charAt(i);
                char c2 = s2.charAt(i);
                if (c1 < 'a' || c1 > 'z' || c2 < 'a' || c2 > 'z') {
                    valid = false;
                    break;
                }
                counts[c1 - 'a']++;
                counts[c2 - 'a']--;
            }

            if (valid) {
                for (int count : counts) {
                    if (count != 0) {
                        valid = false;
                        break;
                    }
                }
            }
            System.out.println(valid ? "Strings are anagrams" : "Not anagrams");
        }

        sc.close();
    }
}
