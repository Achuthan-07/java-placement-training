import java.util.Scanner;

public class Q41_MiniAtmSwitch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double balance = 1000.0;
        boolean running = true;

        while (running) {
            System.out.println("\n1. Check Balance  2. Deposit  3. Withdraw  4. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.printf("Current Balance: %.2f%n", balance);
                    break;
                case 2:
                    System.out.print("Enter deposit amount: ");
                    double deposit = sc.nextDouble();
                    if (deposit > 0) {
                        balance += deposit;
                        System.out.printf("Deposited. New Balance: %.2f%n", balance);
                    } else {
                        System.out.println("Invalid deposit amount");
                    }
                    break;
                case 3:
                    System.out.print("Enter withdrawal amount: ");
                    double withdraw = sc.nextDouble();
                    if (withdraw > 0 && withdraw <= balance) {
                        balance -= withdraw;
                        System.out.printf("Withdrawn. New Balance: %.2f%n", balance);
                    } else {
                        System.out.println("Insufficient balance or invalid amount");
                    }
                    break;
                case 4:
                    System.out.println("Thank you for using the ATM!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice");
            }
        }

        sc.close();
    }
}
