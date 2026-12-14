import java.util.Scanner;

public class Q15_LongestWord {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String str = sc.nextLine().trim();

        if (str.isEmpty()) {
            System.out.println("No words entered");
        } else {
            String[] words = str.split("\\s+");
            String longest = words[0];
            for (String word : words) {
                if (word.length() > longest.length()) {
                    longest = word;
                }
            }
            System.out.println("Longest word: " + longest + " (length " + longest.length() + ")");
        }

        sc.close();
    }
}
