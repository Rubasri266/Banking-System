import java.util.Scanner;

public class BankingSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double balance = 0;

        while (true) {
            System.out.println("\n1.Deposit  2.Withdraw  3.Balance  4.Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            if (choice == 1) {
                System.out.print("Amount: ");
                double amount = sc.nextDouble();
                if (amount > 0) balance += amount;
                else System.out.println("Invalid amount");
            } else if (choice == 2) {
                System.out.print("Amount: ");
                double amount = sc.nextDouble();
                if (amount > 0 && amount <= balance) balance -= amount;
                else System.out.println("Invalid amount or low balance");
            } else if (choice == 3) {
                System.out.println("Balance: " + balance);
            } else if (choice == 4) {
                break;
            } else {
                System.out.println("Invalid choice");
            }
        }
        sc.close();
    }
}