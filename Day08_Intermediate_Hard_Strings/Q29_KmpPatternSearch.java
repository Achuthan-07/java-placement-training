import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Q29_KmpPatternSearch {
    static int[] buildLps(String pattern) {
        int[] lps = new int[pattern.length()];
        int len = 0, i = 1;
        while (i < pattern.length()) {
            if (pattern.charAt(i) == pattern.charAt(len)) {
                lps[i++] = ++len;
            } else if (len != 0) {
                len = lps[len - 1];
            } else {
                lps[i++] = 0;
            }
        }
        return lps;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter text: ");
        String text = sc.nextLine();
        System.out.print("Enter pattern: ");
        String pattern = sc.nextLine();

        List<Integer> matches = new ArrayList<>();
        if (!pattern.isEmpty() && text.length() >= pattern.length()) {
            int[] lps = buildLps(pattern);
            int i = 0, j = 0;
            while (i < text.length()) {
                if (text.charAt(i) == pattern.charAt(j)) {
                    i++;
                    j++;
                    if (j == pattern.length()) {
                        matches.add(i - j);
                        j = lps[j - 1];
                    }
                } else if (j != 0) {
                    j = lps[j - 1];
                } else {
                    i++;
                }
            }
        }

        System.out.println(matches.isEmpty() ? "Pattern not found" : "Pattern found at indices: " + matches);

        sc.close();
    }
}
