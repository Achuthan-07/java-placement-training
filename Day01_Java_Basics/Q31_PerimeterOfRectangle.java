import java.util.Scanner;

public class Q31_PerimeterOfRectangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter length and breadth: ");
        double length = sc.nextDouble();
        double breadth = sc.nextDouble();

        double perimeter = 2 * (length + breadth);
        System.out.printf("Perimeter of rectangle: %.2f%n", perimeter);

        sc.close();
    }
}
