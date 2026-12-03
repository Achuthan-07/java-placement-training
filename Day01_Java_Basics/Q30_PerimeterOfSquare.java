import java.util.Scanner;

public class Q30_PerimeterOfSquare {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter side of square: ");
        double side = sc.nextDouble();

        double perimeter = 4 * side;
        System.out.printf("Perimeter of square: %.2f%n", perimeter);

        sc.close();
    }
}
