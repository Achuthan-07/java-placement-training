import java.util.Scanner;

public class Q03_DecimalToBinary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a non-negative integer: ");
        int n = sc.nextInt();

        if (n < 0) {
            System.out.println("Please enter a non-negative integer");
        } else if (n == 0) {
            System.out.println("Binary: 0");
        } else {
            StringBuilder binary = new StringBuilder();
            int temp = n;
            while (temp > 0) {
                binary.append(temp % 2);
                temp /= 2;
            }
            System.out.println("Binary: " + binary.reverse());
        }

        sc.close();
    }
}
