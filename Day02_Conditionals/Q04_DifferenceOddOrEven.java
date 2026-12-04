import java.util.Scanner;

public class Q04_DifferenceOddOrEven {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter two numbers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();

        int diff = a - b;
        if (diff % 2 == 0) {
            System.out.println("Difference (" + diff + ") is even");
        } else {
            System.out.println("Difference (" + diff + ") is odd");
        }

        sc.close();
    }
}
