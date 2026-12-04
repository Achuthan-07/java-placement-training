import java.util.Scanner;

public class Q17_SameLastDigit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter two numbers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();

        if (Math.abs(a) % 10 == Math.abs(b) % 10) {
            System.out.println("Both numbers have the same last digit");
        } else {
            System.out.println("Numbers do not have the same last digit");
        }

        sc.close();
    }
}
