import java.util.Scanner;

public class Q30_ValidTriangleSides {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter three sides: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        if (a > 0 && b > 0 && c > 0 && a + b > c && b + c > a && a + c > b) {
            System.out.println("Valid triangle");
        } else {
            System.out.println("Not a valid triangle");
        }

        sc.close();
    }
}
