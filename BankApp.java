package backend;

import java.util.Scanner;

public class BankApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Account acc = new SavingsAccount(101, "Rithish", 5000);
        while (true) {
            System.out.println("\n1.Deposit 2.Withdraw 3.Balance 4.Interest 5.Exit");
            int choice = sc.nextInt();

            try {
                switch (choice) {
                    case 1:
                        System.out.print("Amount: ");
                        acc.deposit(sc.nextDouble());
                        break;

                    case 2:
                        System.out.print("Amount: ");
                        acc.withdraw(sc.nextDouble());
                        break;

                    case 3:
                        System.out.println("Balance: " + acc.getBalance());
                        break;

                    case 4:
                        System.out.println("Interest: " + acc.calculateInterest());
                        break;

                    case 5:
                        sc.close();
                        System.exit(0);

                }
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
