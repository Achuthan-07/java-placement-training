import java.util.Scanner;

public class Q19_ProductSign {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter two numbers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();

        long product = (long) a * b;
        if (product > 0) {
            System.out.println("Product (" + product + ") is positive");
        } else if (product < 0) {
            System.out.println("Product (" + product + ") is negative");
        } else {
            System.out.println("Product is zero");
        }

        sc.close();
    }
}
