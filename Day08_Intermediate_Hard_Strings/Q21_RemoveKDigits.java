import java.util.Scanner;

public class Q21_RemoveKDigits {
    static String removeKdigits(String num, int k) {
        StringBuilder stack = new StringBuilder();
        for (char digit : num.toCharArray()) {
            while (k > 0 && stack.length() > 0 && stack.charAt(stack.length() - 1) > digit) {
                stack.deleteCharAt(stack.length() - 1);
                k--;
            }
            stack.append(digit);
        }
        while (k > 0 && stack.length() > 0) {
            stack.deleteCharAt(stack.length() - 1);
            k--;
        }

        int idx = 0;
        while (idx < stack.length() && stack.charAt(idx) == '0') {
            idx++;
        }
        String res = stack.substring(idx);
        return res.isEmpty() ? "0" : res;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter numeric string: ");
        String num = sc.nextLine().trim();
        System.out.print("Enter K: ");
        int k = sc.nextInt();

        System.out.println("Smallest possible number: " + removeKdigits(num, k));

        sc.close();
    }
}
