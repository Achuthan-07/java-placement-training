import java.util.Scanner;

public class Q07_RomanToInteger {
    static int romanValue(char ch) {
        return switch (ch) {
            case 'I' -> 1;
            case 'V' -> 5;
            case 'X' -> 10;
            case 'L' -> 50;
            case 'C' -> 100;
            case 'D' -> 500;
            case 'M' -> 1000;
            default -> 0;
        };
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Roman numeral: ");
        String roman = sc.nextLine().trim().toUpperCase();

        int total = 0;
        for (int i = 0; i < roman.length(); i++) {
            int curr = romanValue(roman.charAt(i));
            int next = (i + 1 < roman.length()) ? romanValue(roman.charAt(i + 1)) : 0;
            if (curr < next) {
                total -= curr;
            } else {
                total += curr;
            }
        }

        System.out.println("Integer value: " + total);

        sc.close();
    }
}
