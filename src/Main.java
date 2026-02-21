import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        // Create a single Scanner
        Scanner scanner = new Scanner(System.in);

        // Create a account
        BankAccount account = new BankAccount(1500.00);

        // Create a demo user linked to that account
        User user = new User("kaan", "1234", account);

        // Create the ATM and start the session
        ATM atm = new ATM(scanner);
        atm.start(user);

        // Close scanner resource when program ends
        scanner.close();
    }
}
