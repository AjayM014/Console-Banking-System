
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<BankAccount> accounts = new ArrayList<>();

        while (true) {

            System.out.println("\n===== CONSOLE BANKING SYSTEM =====");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Check Balance");
            System.out.println("5. Transaction History");
            System.out.println("6. Exit");

            try {
                System.out.print("Enter choice: ");
                int choice = Integer.parseInt(sc.nextLine());

                if (choice == 1) {

                    System.out.print("Enter name: ");
                    String name = sc.nextLine();

                    if (name.trim().isEmpty()) {
                        System.out.println("Name cannot be empty!");
                        continue;
                    }

                    System.out.print("Enter account number: ");
                    int number = Integer.parseInt(sc.nextLine());

                    boolean exists = false;

                    for (BankAccount a : accounts) {
                        if (a.getAccountNumber() == number) {
                            exists = true;
                            break;
                        }
                    }

                    if (number <= 0 || exists) {
                        System.out.println("Invalid or existing account number!");
                        continue;
                    }

                    System.out.print("Enter initial deposit: ");
                    double amount = Double.parseDouble(sc.nextLine());

                    if (amount < 0) {
                        System.out.println("Invalid initial deposit!");
                        continue;
                    }

                    accounts.add(new SavingsAccount(name, number, amount));

                    System.out.println("Account created successfully!");

                } else if (choice >= 2 && choice <= 5) {

                    System.out.print("Enter account number: ");
                    int number = Integer.parseInt(sc.nextLine());

                    BankAccount selected = null;

                    for (BankAccount a : accounts) {
                        if (a.getAccountNumber() == number) {
                            selected = a;
                            break;
                        }
                    }

                    if (selected == null) {
                        System.out.println("Account not found!");
                        continue;
                    }

                    try {
                        switch (choice) {

                            case 2:
                                System.out.print("Enter deposit amount: ");
                                selected.deposit(Double.parseDouble(sc.nextLine()));
                                break;

                            case 3:
                                System.out.print("Enter withdrawal amount: ");
                                selected.withdraw(Double.parseDouble(sc.nextLine()));
                                break;

                            case 4:
                                selected.checkBalance();
                                break;

                            case 5:
                                selected.showTransactions();
                                break;
                        }

                    } catch (IllegalArgumentException e) {
                        System.out.println("Error: " + e.getMessage());
                    }

                } else if (choice == 6) {
                    System.out.println("Thank you for using our bank!");
                    break;

                } else {
                    System.out.println("Invalid choice!");
                }

            } catch (NumberFormatException e) {
                System.out.println("Please enter valid numeric input!");
            }
        }

        sc.close();
    }
}
