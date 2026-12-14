import java.util.Scanner;

public class Q19_CheckOnlyDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        boolean onlyDigits = !str.isEmpty();
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (ch < '0' || ch > '9') {
                onlyDigits = false;
                break;
            }
        }

        System.out.println(onlyDigits ? "Contains only digits" : "Does not contain only digits");

        sc.close();
    }
}
