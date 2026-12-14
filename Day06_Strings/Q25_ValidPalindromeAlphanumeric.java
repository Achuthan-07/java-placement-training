import java.util.Scanner;

public class Q25_ValidPalindromeAlphanumeric {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        int left = 0, right = str.length() - 1;
        boolean valid = true;
        while (left < right) {
            while (left < right && !Character.isLetterOrDigit(str.charAt(left))) {
                left++;
            }
            while (left < right && !Character.isLetterOrDigit(str.charAt(right))) {
                right--;
            }
            if (Character.toLowerCase(str.charAt(left)) != Character.toLowerCase(str.charAt(right))) {
                valid = false;
                break;
            }
            left++;
            right--;
        }

        System.out.println(valid ? "Valid palindrome" : "Not a valid palindrome");

        sc.close();
    }
}
