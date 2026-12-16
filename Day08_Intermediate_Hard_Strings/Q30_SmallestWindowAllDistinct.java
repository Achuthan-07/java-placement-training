import java.util.Scanner;

public class Q30_SmallestWindowAllDistinct {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String s = sc.nextLine();

        if (s.isEmpty()) {
            System.out.println("Smallest window: \"\"");
        } else {
            boolean[] seen = new boolean[128];
            int totalDistinct = 0;
            for (char ch : s.toCharArray()) {
                if (!seen[ch]) {
                    seen[ch] = true;
                    totalDistinct++;
                }
            }

            int[] count = new int[128];
            int formed = 0, left = 0;
            int minLen = Integer.MAX_VALUE, minStart = 0;

            for (int right = 0; right < s.length(); right++) {
                char c = s.charAt(right);
                if (count[c] == 0) {
                    formed++;
                }
                count[c]++;

                while (formed == totalDistinct) {
                    if (right - left + 1 < minLen) {
                        minLen = right - left + 1;
                        minStart = left;
                    }
                    char leftChar = s.charAt(left);
                    count[leftChar]--;
                    if (count[leftChar] == 0) {
                        formed--;
                    }
                    left++;
                }
            }

            System.out.println("Smallest window with all distinct chars: \""
                    + s.substring(minStart, minStart + minLen) + "\" (length " + minLen + ")");
        }

        sc.close();
    }
}
