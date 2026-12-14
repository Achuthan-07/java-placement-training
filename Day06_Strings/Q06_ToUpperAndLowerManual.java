import java.util.Scanner;

public class Q06_ToUpperAndLowerManual {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        StringBuilder upper = new StringBuilder();
        StringBuilder lower = new StringBuilder();

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            upper.append((ch >= 'a' && ch <= 'z') ? (char) (ch - 32) : ch);
            lower.append((ch >= 'A' && ch <= 'Z') ? (char) (ch + 32) : ch);
        }

        System.out.println("Uppercase: " + upper);
        System.out.println("Lowercase: " + lower);

        sc.close();
    }
}
