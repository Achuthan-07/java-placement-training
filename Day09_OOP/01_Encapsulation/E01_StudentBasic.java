public class E01_StudentBasic {
    static class Student {
        private String name;
        private int rollNo;
        private double marks;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public int getRollNo() {
            return rollNo;
        }

        public void setRollNo(int rollNo) {
            this.rollNo = rollNo;
        }

        public double getMarks() {
            return marks;
        }

        public void setMarks(double marks) {
            if (marks >= 0 && marks <= 100) {
                this.marks = marks;
            }
        }
    }

    public static void main(String[] args) {
        Student s = new Student();
        s.setName("Aarav");
        s.setRollNo(101);
        s.setMarks(92.5);

        System.out.println("Name: " + s.getName() + ", Roll No: " + s.getRollNo() + ", Marks: " + s.getMarks());
    }
}
