import java.util.Scanner;

public class Q12_GcdAndLcm {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter two positive numbers: ");
        int a = Math.abs(sc.nextInt());
        int b = Math.abs(sc.nextInt());

        int x = a, y = b;
        while (y != 0) {
            int rem = x % y;
            x = y;
            y = rem;
        }

        int gcd = x;
        long lcm = (gcd == 0) ? 0 : ((long) a * b) / gcd;
        System.out.println("GCD: " + gcd + ", LCM: " + lcm);

        sc.close();
    }
}
