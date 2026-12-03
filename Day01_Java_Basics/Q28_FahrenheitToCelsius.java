import java.util.Scanner;

public class Q28_FahrenheitToCelsius {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter temperature in Fahrenheit: ");
        double fahrenheit = sc.nextDouble();

        double celsius = (fahrenheit - 32) * 5.0 / 9.0;
        System.out.printf("Celsius: %.2f%n", celsius);

        sc.close();
    }
}
