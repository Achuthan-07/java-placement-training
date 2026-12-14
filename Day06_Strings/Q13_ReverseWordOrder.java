import java.util.Scanner;

public class Q13_ReverseWordOrder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String str = sc.nextLine().trim();

        if (str.isEmpty()) {
            System.out.println("Reversed sentence: ");
        } else {
            String[] words = str.split("\\s+");
            StringBuilder result = new StringBuilder();
            for (int i = words.length - 1; i >= 0; i--) {
                result.append(words[i]);
                if (i > 0) {
                    result.append(' ');
                }
            }
            System.out.println("Reversed sentence: " + result);
        }

        sc.close();
    }
}
