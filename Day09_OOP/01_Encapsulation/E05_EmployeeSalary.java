public class E05_EmployeeSalary {
    static class Employee {
        private final String name;
        private double salary;

        public Employee(String name, double salary) {
            this.name = name;
            this.salary = Math.max(0.0, salary);
        }

        public void giveRaise(double percent) {
            if (percent > 0) {
                salary += salary * (percent / 100.0);
            }
        }

        public double getSalary() {
            return salary;
        }

        public String getName() {
            return name;
        }
    }

    public static void main(String[] args) {
        Employee emp = new Employee("Priya", 50000);
        emp.giveRaise(10);
        emp.giveRaise(-5);
        System.out.printf("%s salary: %.2f%n", emp.getName(), emp.getSalary());
    }
}
