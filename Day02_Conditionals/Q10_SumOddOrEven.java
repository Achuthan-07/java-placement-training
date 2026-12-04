import java.util.Scanner;

public class Q10_SumOddOrEven {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter two numbers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();

        int sum = a + b;
        if (sum % 2 == 0) {
            System.out.println("Sum (" + sum + ") is even");
        } else {
            System.out.println("Sum (" + sum + ") is odd");
        }

        sc.close();
    }
}
