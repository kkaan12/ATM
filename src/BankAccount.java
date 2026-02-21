// BankAccount represents a simple bank account that holds a balance.
// It provides deposit and withdraw operations with basic validation.
public class BankAccount {
    private double balance;
    public BankAccount(double initialBalance){
        if (initialBalance<0){
            initialBalance = 0;
        }
        this.balance=initialBalance;
    }

    public double getBalance(){
        return balance;
    }
    // Deposits money into the account.
    public boolean deposit(double amount){
        if(amount <= 0) return false;
        balance+=amount;
        return true;
    }
    // Withdraws money from the account.
    public boolean withdraw(double amount){
        if (amount <= 0) return false;
        if (amount > balance) return false;
        balance -= amount;
        return true;
    }
}
