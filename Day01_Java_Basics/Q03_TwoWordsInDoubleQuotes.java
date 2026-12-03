import java.util.Scanner;

public class Q03_TwoWordsInDoubleQuotes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter two words: ");
        String word1 = sc.next();
        String word2 = sc.next();

        System.out.println("\"" + word1 + " " + word2 + "\"");

        sc.close();
    }
}
