import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Q24_GenerateValidParentheses {
    static void generate(int n, int open, int close, StringBuilder path, List<String> result) {
        if (path.length() == 2 * n) {
            result.add(path.toString());
            return;
        }
        if (open < n) {
            path.append('(');
            generate(n, open + 1, close, path, result);
            path.deleteCharAt(path.length() - 1);
        }
        if (close < open) {
            path.append(')');
            generate(n, open, close + 1, path, result);
            path.deleteCharAt(path.length() - 1);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of pairs N: ");
        int n = sc.nextInt();

        List<String> result = new ArrayList<>();
        generate(n, 0, 0, new StringBuilder(), result);
        System.out.println("Valid parentheses: " + result);

        sc.close();
    }
}
