import java.util.Scanner;

public class Q12_ReverseEachWord {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String str = sc.nextLine().trim();

        if (str.isEmpty()) {
            System.out.println("Reversed words: ");
        } else {
            String[] words = str.split("\\s+");
            StringBuilder result = new StringBuilder();
            for (int i = 0; i < words.length; i++) {
                StringBuilder reversedWord = new StringBuilder(words[i]).reverse();
                result.append(reversedWord);
                if (i < words.length - 1) {
                    result.append(' ');
                }
            }
            System.out.println("Reversed words: " + result);
        }

        sc.close();
    }
}
