import java.util.Arrays;

public class P05_PrinterOverloading {
    static class Printer {
        void print(int val) {
            System.out.println("int: " + val);
        }

        void print(String text) {
            System.out.println("String: " + text);
        }

        void print(int[] arr) {
            System.out.println("int[]: " + Arrays.toString(arr));
        }
    }

    public static void main(String[] args) {
        Printer p = new Printer();
        p.print(42);
        p.print("Hello Polymorphism");
        p.print(new int[]{1, 2, 3});
    }
}
