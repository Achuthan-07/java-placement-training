public class I02_PersonStudentInheritance {
    static class Person {
        protected final String name;
        protected final int age;

        Person(String name, int age) {
            this.name = name;
            this.age = age;
        }
    }

    static class Student extends Person {
        private final String department;

        Student(String name, int age, String department) {
            super(name, age);
            this.department = department;
        }

        void display() {
            System.out.println(name + ", Age: " + age + ", Dept: " + department);
        }
    }

    public static void main(String[] args) {
        Student s = new Student("Karthik", 20, "CSE");
        s.display();
    }
}
