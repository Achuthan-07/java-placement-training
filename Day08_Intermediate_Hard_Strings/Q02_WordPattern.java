import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Q02_WordPattern {
    static boolean matchesPattern(String pattern, String sentence) {
        String[] words = sentence.trim().split("\\s+");
        if (sentence.trim().isEmpty() || pattern.length() != words.length) {
            return false;
        }
        Map<Character, String> charToWord = new HashMap<>();
        Map<String, Character> wordToChar = new HashMap<>();
        for (int i = 0; i < pattern.length(); i++) {
            char c = pattern.charAt(i);
            String w = words[i];
            if (charToWord.containsKey(c) && !charToWord.get(c).equals(w)) {
                return false;
            }
            if (wordToChar.containsKey(w) && wordToChar.get(w) != c) {
                return false;
            }
            charToWord.put(c, w);
            wordToChar.put(w, c);
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter pattern: ");
        String pattern = sc.nextLine();
        System.out.print("Enter sentence: ");
        String sentence = sc.nextLine();

        System.out.println(matchesPattern(pattern, sentence) ? "Follows pattern" : "Does not follow pattern");

        sc.close();
    }
}
