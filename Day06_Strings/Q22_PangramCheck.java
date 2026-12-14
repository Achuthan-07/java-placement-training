import java.util.Scanner;

public class Q22_PangramCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String str = sc.nextLine().toLowerCase();

        boolean[] present = new boolean[26];
        int uniqueLetters = 0;
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (ch >= 'a' && ch <= 'z' && !present[ch - 'a']) {
                present[ch - 'a'] = true;
                uniqueLetters++;
            }
        }

        System.out.println(uniqueLetters == 26 ? "Pangram" : "Not a pangram");

        sc.close();
    }
}
