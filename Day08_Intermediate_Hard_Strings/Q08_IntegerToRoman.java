import java.util.Scanner;

public class Q08_IntegerToRoman {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter an integer (1-3999): ");
        int num = sc.nextInt();

        if (num < 1 || num > 3999) {
            System.out.println("Input must be between 1 and 3999");
        } else {
            int[] values = {1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1};
            String[] symbols = {"M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I"};

            StringBuilder roman = new StringBuilder();
            for (int i = 0; i < values.length; i++) {
                while (num >= values[i]) {
                    num -= values[i];
                    roman.append(symbols[i]);
                }
            }
            System.out.println("Roman numeral: " + roman);
        }

        sc.close();
    }
}
