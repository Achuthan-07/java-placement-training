public class I05_EmployeeManagerBonus {
    static class Employee {
        protected final String name;
        protected final double baseSalary;

        Employee(String name, double baseSalary) {
            this.name = name;
            this.baseSalary = baseSalary;
        }

        double calculatePay() {
            return baseSalary;
        }
    }

    static class Manager extends Employee {
        private final double bonus;

        Manager(String name, double baseSalary, double bonus) {
            super(name, baseSalary);
            this.bonus = bonus;
        }

        @Override
        double calculatePay() {
            return super.calculatePay() + bonus;
        }
    }

    public static void main(String[] args) {
        Employee dev = new Employee("Riya", 60000);
        Manager mgr = new Manager("Vikram", 80000, 15000);
        System.out.println(dev.name + " pay: " + dev.calculatePay());
        System.out.println(mgr.name + " pay: " + mgr.calculatePay());
    }
}
