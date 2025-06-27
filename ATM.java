import java.util.Scanner;

public class ATM {
    public static double balance;
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int choice;
        double balance = 1000;

        while (true) {
            System.out.println("------choose option--------");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit");
            System.out.print("Choose (1-4): ");
            choice = input.nextInt();

            if (choice == 1) {
                System.out.print("Enter amount: ");
                double amount = input.nextDouble();
                deposit(amount);
            } else if (choice == 2) {
                System.out.print("Enter amount: ");
                double amount = input.nextDouble();
                withdraw(amount);
            } else if (choice == 3) {
                checkBalance();
            } else if (choice == 4) {
                System.out.println(" Goodbye!");
                break;
            } else {
                System.out.println(" Invalid choice.");
            }
        }
    }

    public static void deposit(double amount) {
        balance += amount;
        System.out.println("successfully Deposited: $" + amount);
    }

    public static void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println(" successfully Withdrawn: $" + amount);
        } else {
            System.out.println("sorry Not enough balance!.");
        }
    }

    public static void checkBalance() {
        System.out.println("your Balance is: $" + balance);
    }
}