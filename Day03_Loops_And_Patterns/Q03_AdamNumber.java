import java.util.Scanner;

public class Q03_AdamNumber {
    static long reverse(long num) {
        long rev = 0;
        while (num != 0) {
            rev = rev * 10 + (num % 10);
            num /= 10;
        }
        return rev;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        long n = sc.nextLong();

        long sq = n * n;
        long revN = reverse(n);
        long revSq = revN * revN;

        if (sq == reverse(revSq)) {
            System.out.println(n + " is an Adam number");
        } else {
            System.out.println(n + " is not an Adam number");
        }

        sc.close();
    }
}
