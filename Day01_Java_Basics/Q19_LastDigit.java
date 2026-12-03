import java.util.Scanner;

public class Q19_LastDigit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number N: ");
        int n = sc.nextInt();

        int lastDigit = Math.abs(n) % 10;
        System.out.println("Last digit: " + lastDigit);

        sc.close();
    }
}
