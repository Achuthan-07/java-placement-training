import java.util.Scanner;

public class Q12_CountAndSay {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter N (>= 1): ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("N must be at least 1");
        } else {
            String term = "1";
            for (int step = 2; step <= n; step++) {
                StringBuilder next = new StringBuilder();
                int count = 1;
                for (int i = 1; i <= term.length(); i++) {
                    if (i < term.length() && term.charAt(i) == term.charAt(i - 1)) {
                        count++;
                    } else {
                        next.append(count).append(term.charAt(i - 1));
                        count = 1;
                    }
                }
                term = next.toString();
            }
            System.out.println("Term " + n + ": " + term);
        }

        sc.close();
    }
}
