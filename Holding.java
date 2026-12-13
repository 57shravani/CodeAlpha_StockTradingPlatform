
public class Holding {
    private Stock stock;
    private int quantity;
    private double averageBuyPrice;

    public Holding(Stock stock, int quantity, double averageBuyPrice) {
        this.stock = stock;
        this.quantity = quantity;
        this.averageBuyPrice = averageBuyPrice;
    }

    public Stock getStock() {
        return stock;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getAverageBuyPrice() {
        return averageBuyPrice;
    }

    public void addShares(int newQuantity, double buyPrice) {
        double totalCost =
                (quantity * averageBuyPrice) +
                        (newQuantity * buyPrice);

        quantity += newQuantity;
        averageBuyPrice = totalCost / quantity;
    }

    public void removeShares(int sellQuantity) {
        quantity -= sellQuantity;
    }
}
