import java.util.LinkedHashSet;
import java.util.Scanner;
import java.util.Set;

public class Q16_RemoveDuplicateChars {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        Set<Character> seen = new LinkedHashSet<>();
        StringBuilder result = new StringBuilder();
        for (char ch : str.toCharArray()) {
            if (seen.add(ch)) {
                result.append(ch);
            }
        }

        System.out.println("Without duplicates: " + result);

        sc.close();
    }
}
