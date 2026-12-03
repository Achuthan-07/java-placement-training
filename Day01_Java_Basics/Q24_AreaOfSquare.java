import java.util.Scanner;

public class Q24_AreaOfSquare {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter side of square: ");
        double side = sc.nextDouble();

        double area = side * side;
        System.out.printf("Area of square: %.2f%n", area);

        sc.close();
    }
}
