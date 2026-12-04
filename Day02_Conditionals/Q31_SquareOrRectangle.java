import java.util.Scanner;

public class Q31_SquareOrRectangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter four sides: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        int d = sc.nextInt();

        if (a <= 0 || b <= 0 || c <= 0 || d <= 0) {
            System.out.println("Invalid sides");
        } else if (a == b && b == c && c == d) {
            System.out.println("Square");
        } else if ((a == c && b == d) || (a == b && c == d) || (a == d && b == c)) {
            System.out.println("Rectangle");
        } else {
            System.out.println("Neither square nor rectangle");
        }

        sc.close();
    }
}
