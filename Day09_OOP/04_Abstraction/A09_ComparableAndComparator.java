import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class A09_ComparableAndComparator {
    static class Candidate implements Comparable<Candidate> {
        final String name;
        final int score;

        Candidate(String name, int score) {
            this.name = name;
            this.score = score;
        }

        @Override
        public int compareTo(Candidate other) {
            return Integer.compare(other.score, this.score); // default: descending score
        }

        @Override
        public String toString() {
            return name + "(" + score + ")";
        }
    }

    public static void main(String[] args) {
        List<Candidate> list = new ArrayList<>(List.of(
                new Candidate("Achu", 95),
                new Candidate("Vikram", 88),
                new Candidate("Bala", 95)));

        Collections.sort(list);
        System.out.println("By score desc: " + list);

        list.sort(Comparator.comparing((Candidate c) -> c.name));
        System.out.println("By name asc: " + list);
    }
}
