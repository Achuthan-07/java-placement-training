import java.util.Scanner;

public class Q14_TitleCaseSentence {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String str = sc.nextLine().trim();

        if (str.isEmpty()) {
            System.out.println("Title case: ");
        } else {
            String[] words = str.split("\\s+");
            StringBuilder result = new StringBuilder();
            for (int i = 0; i < words.length; i++) {
                String w = words[i];
                result.append(Character.toUpperCase(w.charAt(0)));
                if (w.length() > 1) {
                    result.append(w.substring(1).toLowerCase());
                }
                if (i < words.length - 1) {
                    result.append(' ');
                }
            }
            System.out.println("Title case: " + result);
        }

        sc.close();
    }
}
