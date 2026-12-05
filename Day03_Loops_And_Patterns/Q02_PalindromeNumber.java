import java.util.Scanner;

public class Q02_PalindromeNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        if (n < 0) {
            System.out.println(n + " is not a palindrome");
        } else {
            int temp = n;
            int rev = 0;

            while (temp != 0) {
                int rem = temp % 10;
                rev = rev * 10 + rem;
                temp /= 10;
            }

            if (rev == n) {
                System.out.println(n + " is a palindrome");
            } else {
                System.out.println(n + " is not a palindrome");
            }
        }

        sc.close();
    }
}
