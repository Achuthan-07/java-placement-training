import java.util.Arrays;

public class E11_ImmutableStudentRecord {
    static final class ImmutableStudent {
        private final String name;
        private final int[] marks;

        public ImmutableStudent(String name, int[] marks) {
            this.name = name;
            this.marks = Arrays.copyOf(marks, marks.length);
        }

        public String getName() {
            return name;
        }

        public int[] getMarks() {
            return Arrays.copyOf(marks, marks.length);
        }
    }

    public static void main(String[] args) {
        int[] raw = {90, 85, 95};
        ImmutableStudent student = new ImmutableStudent("Meera", raw);
        raw[0] = 0; // caller mutates original array

        int[] fetched = student.getMarks();
        fetched[1] = 0; // caller mutates returned array

        System.out.println(student.getName() + " marks safely preserved: " + Arrays.toString(student.getMarks()));
    }
}
