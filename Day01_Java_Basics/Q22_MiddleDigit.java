import java.util.Scanner;

public class Q22_MiddleDigit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a 3-digit number: ");
        int n = Math.abs(sc.nextInt());

        int middleDigit = (n / 10) % 10;
        System.out.println("Middle digit: " + middleDigit);

        sc.close();
    }
}
