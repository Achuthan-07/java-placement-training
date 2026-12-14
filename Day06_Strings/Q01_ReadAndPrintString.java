import java.util.Scanner;

public class Q01_ReadAndPrintString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        int manualLength = 0;
        for (char ignored : str.toCharArray()) {
            manualLength++;
        }

        System.out.println("String: " + str);
        System.out.println("Length: " + manualLength);

        sc.close();
    }
}
