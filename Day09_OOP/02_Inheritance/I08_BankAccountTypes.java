public class I08_BankAccountTypes {
    static class Account {
        protected final String owner;
        protected double balance;

        Account(String owner, double balance) {
            this.owner = owner;
            this.balance = balance;
        }

        void deposit(double amt) {
            if (amt > 0) {
                balance += amt;
            }
        }

        boolean withdraw(double amt) {
            if (amt > 0 && amt <= balance) {
                balance -= amt;
                return true;
            }
            return false;
        }
    }

    static class SavingsAccount extends Account {
        private final double interestRate;

        SavingsAccount(String owner, double balance, double interestRate) {
            super(owner, balance);
            this.interestRate = interestRate;
        }

        void applyInterest() {
            balance += balance * interestRate / 100.0;
        }
    }

    static class CurrentAccount extends Account {
        private final double overdraftLimit;

        CurrentAccount(String owner, double balance, double overdraftLimit) {
            super(owner, balance);
            this.overdraftLimit = overdraftLimit;
        }

        @Override
        boolean withdraw(double amt) {
            if (amt > 0 && amt <= balance + overdraftLimit) {
                balance -= amt;
                return true;
            }
            return false;
        }
    }

    public static void main(String[] args) {
        SavingsAccount sa = new SavingsAccount("Divya", 10000, 4.0);
        sa.applyInterest();
        System.out.println("Savings balance: " + sa.balance);

        CurrentAccount ca = new CurrentAccount("Arjun", 5000, 3000);
        System.out.println("Overdraft withdraw 7500: " + ca.withdraw(7500) + ", balance: " + ca.balance);
    }
}
