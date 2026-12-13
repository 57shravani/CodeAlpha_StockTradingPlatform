
import java.time.LocalDateTime;

public class Transaction {
    private String type;
    private String symbol;
    private int quantity;
    private double price;
    private String date;

    public Transaction(String type, String symbol,
                       int quantity, double price) {
        this.type = type;
        this.symbol = symbol;
        this.quantity = quantity;
        this.price = price;
        this.date = LocalDateTime.now().toString();
    }

    public Transaction(String type, String symbol,
                       int quantity, double price, String date) {
        this.type = type;
        this.symbol = symbol;
        this.quantity = quantity;
        this.price = price;
        this.date = date;
    }

    public String toFileLine() {
        return type + "|" + symbol + "|" +
                quantity + "|" + price + "|" + date;
    }

    public void displayTransaction() {
        System.out.printf(
                "%s | %s | Quantity: %d | Price: Rs. %.2f | Date: %s%n",
                type, symbol, quantity, price, date
        );
    }
}
