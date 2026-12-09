import java.util.Scanner;

public class Q06_PowerWithoutMathPow {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter base and non-negative exponent: ");
        long base = sc.nextLong();
        int exp = sc.nextInt();

        if (exp < 0) {
            System.out.println("Exponent must be non-negative");
        } else {
            long result = 1;
            long b = base;
            int e = exp;
            while (e > 0) {
                if ((e & 1) == 1) {
                    result *= b;
                }
                b *= b;
                e >>= 1;
            }
            System.out.println(base + "^" + exp + " = " + result);
        }

        sc.close();
    }
}
