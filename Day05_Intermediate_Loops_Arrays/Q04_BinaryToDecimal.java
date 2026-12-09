import java.util.Scanner;

public class Q04_BinaryToDecimal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a binary number: ");
        long bin = sc.nextLong();

        long decimal = 0;
        long base = 1;
        boolean valid = bin >= 0;

        long temp = bin;
        while (temp > 0) {
            long digit = temp % 10;
            if (digit != 0 && digit != 1) {
                valid = false;
                break;
            }
            decimal += digit * base;
            base *= 2;
            temp /= 10;
        }

        if (valid) {
            System.out.println("Decimal: " + decimal);
        } else {
            System.out.println("Invalid binary number");
        }

        sc.close();
    }
}
