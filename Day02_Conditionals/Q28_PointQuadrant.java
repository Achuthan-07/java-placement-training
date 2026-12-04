import java.util.Scanner;

public class Q28_PointQuadrant {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter x and y coordinates: ");
        int x = sc.nextInt();
        int y = sc.nextInt();

        if (x > 0 && y > 0) {
            System.out.println("First Quadrant (Q1)");
        } else if (x < 0 && y > 0) {
            System.out.println("Second Quadrant (Q2)");
        } else if (x < 0 && y < 0) {
            System.out.println("Third Quadrant (Q3)");
        } else if (x > 0 && y < 0) {
            System.out.println("Fourth Quadrant (Q4)");
        } else if (x == 0 && y == 0) {
            System.out.println("Origin (0, 0)");
        } else if (x == 0) {
            System.out.println("Lies on Y-axis");
        } else {
            System.out.println("Lies on X-axis");
        }

        sc.close();
    }
}
