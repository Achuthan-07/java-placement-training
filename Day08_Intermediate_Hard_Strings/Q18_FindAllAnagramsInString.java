import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Q18_FindAllAnagramsInString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter string s: ");
        String s = sc.nextLine();
        System.out.print("Enter pattern p: ");
        String p = sc.nextLine();

        List<Integer> indices = new ArrayList<>();
        if (!p.isEmpty() && s.length() >= p.length()) {
            int[] pCount = new int[128];
            int[] sCount = new int[128];
            for (int i = 0; i < p.length(); i++) {
                pCount[p.charAt(i)]++;
                sCount[s.charAt(i)]++;
            }
            if (Arrays.equals(pCount, sCount)) {
                indices.add(0);
            }
            for (int i = p.length(); i < s.length(); i++) {
                sCount[s.charAt(i)]++;
                sCount[s.charAt(i - p.length())]--;
                if (Arrays.equals(pCount, sCount)) {
                    indices.add(i - p.length() + 1);
                }
            }
        }

        System.out.println("Anagram start indices: " + indices);

        sc.close();
    }
}
