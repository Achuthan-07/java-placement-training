import java.util.Scanner;

public class Q35_SameLastDigitYears {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter two years: ");
        int y1 = sc.nextInt();
        int y2 = sc.nextInt();

        if (Math.abs(y1) % 10 == Math.abs(y2) % 10) {
            System.out.println("Both years have the same last digit");
        } else {
            System.out.println("Years do not have the same last digit");
        }

        sc.close();
    }
}
