import java.util.Scanner;

public class Q11_CountWords {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String str = sc.nextLine().trim();

        int count = str.isEmpty() ? 0 : str.split("\\s+").length;
        System.out.println("Word count: " + count);

        sc.close();
    }
}
