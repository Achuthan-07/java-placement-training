import java.util.Scanner;

public class Q26_LongestCommonPrefix {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of strings N: ");
        int n = sc.nextInt();
        sc.nextLine();

        if (n <= 0) {
            System.out.println("Longest common prefix: ");
        } else {
            String[] words = new String[n];
            System.out.println("Enter " + n + " strings:");
            for (int i = 0; i < n; i++) {
                words[i] = sc.nextLine();
            }

            String prefix = words[0];
            for (int i = 1; i < n; i++) {
                while (!words[i].startsWith(prefix)) {
                    prefix = prefix.substring(0, prefix.length() - 1);
                    if (prefix.isEmpty()) {
                        break;
                    }
                }
            }

            System.out.println("Longest common prefix: \"" + prefix + "\"");
        }

        sc.close();
    }
}
