import java.util.Arrays;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Q25_WordBreakCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter string s: ");
        String s = sc.nextLine().trim();
        System.out.print("Enter dictionary words separated by spaces: ");
        String dictLine = sc.nextLine().trim();

        Set<String> dict = new HashSet<>();
        if (!dictLine.isEmpty()) {
            dict.addAll(Arrays.asList(dictLine.split("\\s+")));
        }

        boolean[] dp = new boolean[s.length() + 1];
        dp[0] = true;
        for (int i = 1; i <= s.length(); i++) {
            for (int j = 0; j < i; j++) {
                if (dp[j] && dict.contains(s.substring(j, i))) {
                    dp[i] = true;
                    break;
                }
            }
        }

        System.out.println(dp[s.length()] ? "Can be segmented" : "Cannot be segmented");

        sc.close();
    }
}
