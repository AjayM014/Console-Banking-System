
public class SavingsAccount extends BankAccount {

    public SavingsAccount(String name, int number, double balance) {
        super(name, number, balance);
    }

    public void displayAccountType() {
        System.out.println("Account Type: Savings Account");
    }
}
