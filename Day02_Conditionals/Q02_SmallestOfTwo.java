import java.util.Scanner;

public class Q02_SmallestOfTwo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter two numbers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();

        if (a < b) {
            System.out.println(a + " is smallest");
        } else if (b < a) {
            System.out.println(b + " is smallest");
        } else {
            System.out.println("Both numbers are equal");
        }

        sc.close();
    }
}
