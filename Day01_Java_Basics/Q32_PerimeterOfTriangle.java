import java.util.Scanner;

public class Q32_PerimeterOfTriangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter three sides of triangle: ");
        double a = sc.nextDouble();
        double b = sc.nextDouble();
        double c = sc.nextDouble();

        double perimeter = a + b + c;
        System.out.printf("Perimeter of triangle: %.2f%n", perimeter);

        sc.close();
    }
}
