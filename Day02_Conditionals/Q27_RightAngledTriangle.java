import java.util.Scanner;

public class Q27_RightAngledTriangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter three sides of triangle: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        boolean valid = a > 0 && b > 0 && c > 0 && (a + b > c && b + c > a && a + c > b);
        if (!valid) {
            System.out.println("Not a valid triangle");
        } else if (a * a + b * b == c * c || b * b + c * c == a * a || a * a + c * c == b * b) {
            System.out.println("Right-angled triangle");
        } else {
            System.out.println("Not a right-angled triangle");
        }

        sc.close();
    }
}
