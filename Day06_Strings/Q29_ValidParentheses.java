import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

public class Q29_ValidParentheses {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter brackets string: ");
        String str = sc.nextLine();

        Deque<Character> stack = new ArrayDeque<>();
        boolean valid = true;

        for (char ch : str.toCharArray()) {
            if (ch == '(') {
                stack.push(')');
            } else if (ch == '{') {
                stack.push('}');
            } else if (ch == '[') {
                stack.push(']');
            } else if (ch == ')' || ch == '}' || ch == ']') {
                if (stack.isEmpty() || stack.pop() != ch) {
                    valid = false;
                    break;
                }
            }
        }

        if (!stack.isEmpty()) {
            valid = false;
        }

        System.out.println(valid ? "Balanced parentheses" : "Not balanced");

        sc.close();
    }
}
