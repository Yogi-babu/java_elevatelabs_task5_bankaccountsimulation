import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transaction {
    private final LocalDateTime timestamp;
    private final String type;
    private final double amount;
    private final double postBalance;

    public Transaction(String type, double amount, double postBalance) {
        this.timestamp = LocalDateTime.now();
        this.type = type;
        this.amount = amount;
        this.postBalance = postBalance;
    }

    @Override
    public String toString() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return String.format("%s | %-8s | %10.2f | Balance: %10.2f",
                timestamp.format(fmt), type, amount, postBalance);
    }
}
