import java.util.Scanner;

public class Q29_ValidTriangleAngles {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter three angles: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        if (a > 0 && b > 0 && c > 0 && (a + b + c == 180)) {
            System.out.println("Valid triangle");
        } else {
            System.out.println("Not a valid triangle");
        }

        sc.close();
    }
}
