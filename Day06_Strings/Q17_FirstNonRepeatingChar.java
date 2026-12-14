import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class Q17_FirstNonRepeatingChar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        Map<Character, Integer> freq = new LinkedHashMap<>();
        for (char ch : str.toCharArray()) {
            freq.put(ch, freq.getOrDefault(ch, 0) + 1);
        }

        Character answer = null;
        for (Map.Entry<Character, Integer> entry : freq.entrySet()) {
            if (entry.getValue() == 1) {
                answer = entry.getKey();
                break;
            }
        }

        if (answer == null) {
            System.out.println("No non-repeating character found");
        } else {
            System.out.println("First non-repeating character: " + answer);
        }

        sc.close();
    }
}
