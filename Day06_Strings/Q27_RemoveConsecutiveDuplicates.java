import java.util.Scanner;

public class Q27_RemoveConsecutiveDuplicates {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        StringBuilder result = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (result.length() == 0 || result.charAt(result.length() - 1) != ch) {
                result.append(ch);
            }
        }

        System.out.println("After removing consecutive duplicates: " + result);

        sc.close();
    }
}
