import java.util.*;
// ATM is the "controller" of the application.
// It handles login, menu display, user input, and calls account operations.
public class ATM {
    private final Scanner scanner;

    private final List<Transaction> history =new ArrayList<>();

    public ATM(Scanner scanner) {
        this.scanner = scanner;
    }
    // Starts the ATM session for the given user:
    // 1) Login check
    // 2) Menu loop
    public void start(User user){
        System.out.println("---- ATM SIM ----"+user.getUsername()+" ----");

        if(!login(user)){
            System.out.println("Too many incorrect attempts!!");
            return;
        }

        boolean running=true;

        // Main menu loop: keeps running until the user chooses "Exit"
        while(running){
            printMenu();
            int choice= readInt("Choice: ");

            switch (choice){
                case 1 -> showBalance(user);
                case 2 -> depositMoney(user);
                case 3 -> withdrawMoney(user);
                case 4 -> showHistory();
                case 5 -> {
                    System.out.println("Logged Out, see you later.");
                    running = false;
                }

                default -> System.out.println("Incorrect choice. Choose between 1-5.");
            }
        }
    }
    // Login flow:
    // User has 3 attempts to enter the correct PIN.
    // Returns true if login successful, false otherwise.
    private boolean login(User user){
        int attemps=3;

        while (attemps>0){
            System.out.print("Enter PIN (Remaining attemps: "+attemps+"): ");
            String input=scanner.nextLine().trim();

            if (user.checkPin(input)){
                System.out.println("Login successful ✅");
                return true;
            } else {
                System.out.println("Incorrect PIN ❌");
                attemps--;
            }
        }
        return false;
    }
    // Prints the ATM menu options.
    private void printMenu(){
        System.out.println("\n--- Menu ---");
        System.out.println("1) View Balance");
        System.out.println("2) Deposit Money");
        System.out.println("3) Withdraw Money");
        System.out.println("4) Transaction History ");
        System.out.println("5) Exit");
    }
    //  Shows the current balance of the user's account.
    private void showBalance(User user){
        double balance=user.getAccount().getBalance();
        System.out.printf("Current Balance: %.2f TL%n", balance);
    }
    // Deposits money into the user's account.
    // Uses deposit() which validates amount > 0.
    private void depositMoney(User user){
        double amount=readDouble("Amount to be deposited: ");
        boolean ok=user.getAccount().deposit(amount);

        if (ok){
            double balanceAfter = user.getAccount().getBalance();
            history.add(new Transaction("DEPOSIT", amount, balanceAfter));
            System.out.println("Deposit successful ✅");
            showBalance(user);
        } else {
            System.out.println("Invalid amount ❌");
        }
    }
    // Withdraws money from the user's account.
    // Uses withdraw() which validates amount and checks sufficient funds.
    private void withdrawMoney(User user){
        double amount=readDouble("Amount to be withdrawn: ");
        boolean ok=user.getAccount().withdraw(amount);

        if (ok){
            double balanceAfter =user.getAccount().getBalance();
            history.add(new Transaction("WITHDRAW", amount, balanceAfter));
            showBalance(user);
        }else {
            System.out.println("Insufficient balance or invalid amount ❌");
        }
    }
    // Safely reads an integer from the user.
    // If the user types something invalid (like "abc"), it will ask again.
    private int readInt(String prompt){
        while (true){
            System.out.print(prompt);
            String input = scanner.nextLine().trim();

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("You need to enter a number!!");
            }

        }
    }
    // Safely reads a double from the user.
    // Also supports comma input (e.g., "10,5") by converting it to "10.5"
    private double readDouble(String prompt){
        while (true){
            System.out.print(prompt);
            String input=scanner.nextLine().trim().replace(",", ".");

            try {
                return Double.parseDouble(input);
            } catch (NumberFormatException e){
                System.out.println("Enter a valid amount (e.g., 150 or 150.5): ");
            }
        }
    }
    // Prints the transaction history to the console.
    private void showHistory(){
        System.out.println("\n ---- Transaction History ----");

        //If no transaction yet, show message.
        if (history.isEmpty()){
            System.out.println("Not transactions yet.");
            return;
        }

        for (int i=0; i<history.size(); i++){
            System.out.println((i+1)+ ") "+history.get(i).format());
        }
    }
}
