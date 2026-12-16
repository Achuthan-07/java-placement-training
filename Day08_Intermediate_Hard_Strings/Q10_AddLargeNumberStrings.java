import java.util.Scanner;

public class Q10_AddLargeNumberStrings {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number string: ");
        String num1 = sc.nextLine().trim();
        System.out.print("Enter second number string: ");
        String num2 = sc.nextLine().trim();

        StringBuilder sum = new StringBuilder();
        int i = num1.length() - 1;
        int j = num2.length() - 1;
        int carry = 0;

        while (i >= 0 || j >= 0 || carry > 0) {
            int d1 = (i >= 0) ? num1.charAt(i--) - '0' : 0;
            int d2 = (j >= 0) ? num2.charAt(j--) - '0' : 0;
            int total = d1 + d2 + carry;
            sum.append(total % 10);
            carry = total / 10;
        }

        System.out.println("Sum: " + sum.reverse());

        sc.close();
    }
}
