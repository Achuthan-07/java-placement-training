import java.util.Objects;

public class I12_ObjectEqualsHashCodeInheritance {
    static class Person {
        private final String id;
        private final String name;

        Person(String id, String name) {
            this.id = id;
            this.name = name;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            Person other = (Person) obj;
            return Objects.equals(id, other.id) && Objects.equals(name, other.name);
        }

        @Override
        public int hashCode() {
            return Objects.hash(id, name);
        }
    }

    static class Employee extends Person {
        private final String role;

        Employee(String id, String name, String role) {
            super(id, name);
            this.role = role;
        }

        @Override
        public boolean equals(Object obj) {
            if (!super.equals(obj)) {
                return false;
            }
            Employee other = (Employee) obj;
            return Objects.equals(role, other.role);
        }

        @Override
        public int hashCode() {
            return Objects.hash(super.hashCode(), role);
        }
    }

    public static void main(String[] args) {
        Person p = new Person("1", "Achu");
        Employee e1 = new Employee("1", "Achu", "SDE");
        Employee e2 = new Employee("1", "Achu", "SDE");
        System.out.println("p.equals(e1): " + p.equals(e1));
        System.out.println("e1.equals(e2): " + e1.equals(e2));
    }
}
