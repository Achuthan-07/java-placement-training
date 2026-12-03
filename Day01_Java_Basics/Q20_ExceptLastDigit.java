import java.util.Scanner;

public class Q20_ExceptLastDigit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number N: ");
        int n = sc.nextInt();

        System.out.println("Digits except last: " + (n / 10));

        sc.close();
    }
}
