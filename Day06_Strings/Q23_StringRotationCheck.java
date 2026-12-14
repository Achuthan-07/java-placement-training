import java.util.Scanner;

public class Q23_StringRotationCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first string: ");
        String s1 = sc.nextLine();
        System.out.print("Enter second string: ");
        String s2 = sc.nextLine();

        boolean isRotation = s1.length() == s2.length() && (s1 + s1).contains(s2);
        System.out.println(isRotation ? "Yes, it is a rotation" : "No, it is not a rotation");

        sc.close();
    }
}
