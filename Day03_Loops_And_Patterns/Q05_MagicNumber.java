import java.util.Scanner;

public class Q05_MagicNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        int temp = Math.abs(n);
        int digitSum = 0;
        while (temp != 0) {
            digitSum += temp % 10;
            temp /= 10;
        }

        int revSum = 0;
        int sumCopy = digitSum;
        while (sumCopy != 0) {
            revSum = revSum * 10 + (sumCopy % 10);
            sumCopy /= 10;
        }

        if (digitSum * revSum == n) {
            System.out.println(n + " is a Magic number (digit sum * reverse = " + n + ")");
        } else {
            System.out.println(n + " is not a Magic number");
        }

        sc.close();
    }
}
