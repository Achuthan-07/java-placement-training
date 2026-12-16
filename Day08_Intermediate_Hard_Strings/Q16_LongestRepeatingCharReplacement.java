import java.util.Scanner;

public class Q16_LongestRepeatingCharReplacement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter string: ");
        String s = sc.nextLine();
        System.out.print("Enter max replacements K: ");
        int k = sc.nextInt();

        int[] freq = new int[128];
        int left = 0, maxFreq = 0, maxLen = 0;

        for (int right = 0; right < s.length(); right++) {
            char ch = s.charAt(right);
            freq[ch]++;
            maxFreq = Math.max(maxFreq, freq[ch]);

            while ((right - left + 1) - maxFreq > k) {
                freq[s.charAt(left)]--;
                left++;
            }
            maxLen = Math.max(maxLen, right - left + 1);
        }

        System.out.println("Longest substring length: " + maxLen);

        sc.close();
    }
}
