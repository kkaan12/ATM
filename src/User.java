// User represents an ATM user.
// It stores the username, PIN, and the user's bank account.
public class User {
    private final String username;
    private final String pin;
    private final BankAccount account;

    public User(String username, String pin, BankAccount account) {
        this.username = username;
        this.pin = pin;
        this.account = account;
    }
    // Checks if the input PIN matches the stored PIN.
    // Using equals() is correct for String comparison in Java.
    public boolean checkPin(String inputPin){
        return pin.equals(inputPin);
    }
    // Returns the username (useful for greetings).
    public String getUsername(){
        return username;
    }
    // Returns the user's account so ATM can operate on it.
    public BankAccount getAccount(){
        return account;
    }
}
