import java.util.Scanner;

public class Q23_AreaOfRectangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter length and breadth: ");
        double length = sc.nextDouble();
        double breadth = sc.nextDouble();

        double area = length * breadth;
        System.out.printf("Area of rectangle: %.2f%n", area);

        sc.close();
    }
}
