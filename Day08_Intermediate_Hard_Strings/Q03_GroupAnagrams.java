import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Q03_GroupAnagrams {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of strings N: ");
        int n = sc.nextInt();
        sc.nextLine();

        Map<String, List<String>> groups = new LinkedHashMap<>();
        System.out.println("Enter " + n + " strings:");
        for (int i = 0; i < n; i++) {
            String word = sc.nextLine();
            char[] chars = word.toCharArray();
            Arrays.sort(chars);
            String key = new String(chars);
            groups.computeIfAbsent(key, ignored -> new ArrayList<>()).add(word);
        }

        System.out.println("Grouped anagrams: " + new ArrayList<>(groups.values()));

        sc.close();
    }
}
