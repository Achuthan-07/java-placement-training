import java.util.Scanner;

public class Q20_AsciiOddOrEven {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a character: ");
        char ch = sc.next().charAt(0);
        int ascii = ch;

        if (ascii % 2 == 0) {
            System.out.println("ASCII value of '" + ch + "' (" + ascii + ") is even");
        } else {
            System.out.println("ASCII value of '" + ch + "' (" + ascii + ") is odd");
        }

        sc.close();
    }
}
