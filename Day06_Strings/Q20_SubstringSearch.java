import java.util.Scanner;

public class Q20_SubstringSearch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter main string: ");
        String text = sc.nextLine();
        System.out.print("Enter substring to find: ");
        String pattern = sc.nextLine();

        int idx = text.indexOf(pattern);
        if (idx != -1) {
            System.out.println("Substring found at index " + idx);
        } else {
            System.out.println("Substring not found");
        }

        sc.close();
    }
}
