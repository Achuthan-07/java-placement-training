import java.util.Scanner;

public class Q28_SumOfNumbersInString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string with digits: ");
        String str = sc.nextLine();

        long sum = 0;
        long current = 0;
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (ch >= '0' && ch <= '9') {
                current = current * 10 + (ch - '0');
            } else {
                sum += current;
                current = 0;
            }
        }
        sum += current;

        System.out.println("Sum of numbers in string: " + sum);

        sc.close();
    }
}
