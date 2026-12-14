import java.util.Scanner;

public class Q24_StringCompression {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        if (str.isEmpty()) {
            System.out.println("Compressed: ");
        } else {
            StringBuilder compressed = new StringBuilder();
            int count = 1;
            for (int i = 1; i <= str.length(); i++) {
                if (i < str.length() && str.charAt(i) == str.charAt(i - 1)) {
                    count++;
                } else {
                    compressed.append(str.charAt(i - 1)).append(count);
                    count = 1;
                }
            }
            System.out.println("Compressed: " + compressed);
        }

        sc.close();
    }
}
