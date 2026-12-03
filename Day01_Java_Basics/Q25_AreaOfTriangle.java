import java.util.Scanner;

public class Q25_AreaOfTriangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter base and height: ");
        double base = sc.nextDouble();
        double height = sc.nextDouble();

        double area = 0.5 * base * height;
        System.out.printf("Area of triangle: %.2f%n", area);

        sc.close();
    }
}
