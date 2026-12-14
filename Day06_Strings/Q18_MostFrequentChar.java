import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class Q18_MostFrequentChar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        if (str.isEmpty()) {
            System.out.println("String is empty");
        } else {
            Map<Character, Integer> freq = new LinkedHashMap<>();
            char maxChar = str.charAt(0);
            int maxCount = 0;

            for (char ch : str.toCharArray()) {
                int count = freq.getOrDefault(ch, 0) + 1;
                freq.put(ch, count);
                if (count > maxCount) {
                    maxCount = count;
                    maxChar = ch;
                }
            }

            System.out.println("Most frequent character: '" + maxChar + "' (" + maxCount + " times)");
        }

        sc.close();
    }
}
