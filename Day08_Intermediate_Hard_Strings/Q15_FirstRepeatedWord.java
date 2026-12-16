import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Q15_FirstRepeatedWord {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String sentence = sc.nextLine().trim();

        if (sentence.isEmpty()) {
            System.out.println("No words entered");
        } else {
            String[] words = sentence.split("\\s+");
            Set<String> seen = new HashSet<>();
            String repeated = null;

            for (String word : words) {
                if (!seen.add(word)) {
                    repeated = word;
                    break;
                }
            }

            if (repeated != null) {
                System.out.println("First repeated word: " + repeated);
            } else {
                System.out.println("No repeated word found");
            }
        }

        sc.close();
    }
}
