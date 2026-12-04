import java.util.Scanner;

public class Q25_CharsEqualOrNot {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter two characters: ");
        char c1 = sc.next().charAt(0);
        char c2 = sc.next().charAt(0);

        if (c1 == c2) {
            System.out.println("Both characters are equal");
        } else {
            System.out.println("Characters are not equal");
        }

        sc.close();
    }
}
