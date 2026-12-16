import java.util.Scanner;

public class Q06_CountPalindromicSubstrings {
    static int countFromCenter(String s, int left, int right) {
        int count = 0;
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            count++;
            left--;
            right++;
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String s = sc.nextLine();

        int total = 0;
        for (int i = 0; i < s.length(); i++) {
            total += countFromCenter(s, i, i);
            total += countFromCenter(s, i, i + 1);
        }

        System.out.println("Total palindromic substrings: " + total);

        sc.close();
    }
}
