public class E06_BankAccountValidation {
    static class BankAccount {
        private final String accountHolder;
        private double balance;
        private int pin;

        public BankAccount(String accountHolder, double initialBalance, int pin) {
            this.accountHolder = accountHolder;
            this.balance = Math.max(0, initialBalance);
            this.pin = pin;
        }

        public boolean deposit(double amount) {
            if (amount <= 0) {
                return false;
            }
            balance += amount;
            return true;
        }

        public boolean withdraw(double amount, int enteredPin) {
            if (enteredPin != pin || amount <= 0 || amount > balance) {
                return false;
            }
            balance -= amount;
            return true;
        }

        public double getBalance(int enteredPin) {
            if (enteredPin != pin) {
                throw new IllegalArgumentException("Incorrect PIN");
            }
            return balance;
        }
    }

    public static void main(String[] args) {
        BankAccount acc = new BankAccount("Achu", 2000, 1234);
        acc.deposit(500);
        System.out.println("Wrong PIN withdraw: " + acc.withdraw(300, 9999));
        System.out.println("Valid withdraw: " + acc.withdraw(700, 1234));
        System.out.println("Balance for " + acc.accountHolder + ": " + acc.getBalance(1234));
    }
}
