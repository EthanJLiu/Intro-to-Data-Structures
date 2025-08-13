public class BankAccount {
    private String accountNumber;
    private double balance;

    public BankAccount (String accNum, double accBalance){
        accountNumber = accNum;
        balance = accBalance;
    }

    public void deposit(double amount) {
        balance += amount;
    }

    public void withdraw(double amount) {
        if (balance - amount < 0) {
            System.out.println("Could not withdrawl full amount. \nTotal withdrawal: $" + balance);
            balance = 0;
        } else {
            balance -= amount;
            System.out.println("Your remaining balance is $" + balance);
        }
            
    }

    public double getBalance() {
        return balance;
    }
}
