import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

// Transaction represents a single ATM operation record (deposit/withdraw).
public class Transaction {
    private final LocalDateTime times;
    private final String type;
    private final double amount;
    private final double balanceAfter;

    public Transaction(String type,double amount, double balanceAfter){
        this.times=LocalDateTime.now();
        this.type=type;
        this.amount=amount;
        this.balanceAfter=balanceAfter;
    }
    // Format date-time in a readable way.
    public String format(){
        DateTimeFormatter fmt= DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return String.format(
                "[%s] %-8s Amount: %.2f TL | Balance After: %.2f TL",
                times.format(fmt),
                type,
                amount,
                balanceAfter
        );
    }
}
