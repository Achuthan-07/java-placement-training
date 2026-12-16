import java.util.Scanner;

public class Q13_IsSubsequence {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter subsequence s: ");
        String s = sc.nextLine();
        System.out.print("Enter target string t: ");
        String t = sc.nextLine();

        int i = 0, j = 0;
        while (i < s.length() && j < t.length()) {
            if (s.charAt(i) == t.charAt(j)) {
                i++;
            }
            j++;
        }

        System.out.println(i == s.length() ? "Yes, it is a subsequence" : "Not a subsequence");

        sc.close();
    }
}
