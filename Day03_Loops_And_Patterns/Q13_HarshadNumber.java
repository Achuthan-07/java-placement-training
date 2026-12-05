import java.util.Scanner;

public class Q13_HarshadNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a positive number: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println(n + " is not a Harshad number");
        } else {
            int temp = n;
            int digitSum = 0;
            while (temp != 0) {
                digitSum += temp % 10;
                temp /= 10;
            }

            if (n % digitSum == 0) {
                System.out.println(n + " is a Harshad (Niven) number");
            } else {
                System.out.println(n + " is not a Harshad (Niven) number");
            }
        }

        sc.close();
    }
}
