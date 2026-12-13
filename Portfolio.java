
import java.util.ArrayList;
import java.io.*;

public class Portfolio {

    private ArrayList<Holding> holdings = new ArrayList<>();
    private ArrayList<Transaction> transactions = new ArrayList<>();
    private ArrayList<Stock> market;

    private double balance = 100000.0;
    private double realizedProfitLoss = 0.0;

    private final String portfolioFile = "portfolio.txt";
    private final String transactionFile = "transactions.txt";

    public Portfolio(ArrayList<Stock> market) {
        this.market = market;
        loadData();
    }

    public double getBalance() {
        return balance;
    }

    private int findHolding(String symbol) {
        for (int i = 0; i < holdings.size(); i++) {
            if (holdings.get(i).getStock().getSymbol()
                    .equalsIgnoreCase(symbol)) {
                return i;
            }
        }
        return -1;
    }

    private Stock findMarketStock(String symbol) {
        for (Stock stock : market) {
            if (stock.getSymbol().equalsIgnoreCase(symbol)) {
                return stock;
            }
        }
        return null;
    }

    public void buyStock(Stock stock, int quantity) {

        if (quantity <= 0) {
            System.out.println("Invalid quantity!");
            return;
        }

        double totalCost = stock.getPrice() * quantity;

        if (totalCost > balance) {
            System.out.println("Insufficient balance!");
            return;
        }

        balance -= totalCost;

        int index = findHolding(stock.getSymbol());

        if (index == -1) {
            holdings.add(new Holding(
                    stock, quantity, stock.getPrice()));
        } else {
            holdings.get(index).addShares(
                    quantity, stock.getPrice());
        }

        transactions.add(new Transaction(
                "BUY", stock.getSymbol(),
                quantity, stock.getPrice()));

        saveData();

        System.out.println("Stock purchased successfully!");
    }

    public void sellStock(Stock stock, int quantity) {

        if (quantity <= 0) {
            System.out.println("Invalid quantity!");
            return;
        }

        int index = findHolding(stock.getSymbol());

        if (index == -1 ||
                holdings.get(index).getQuantity() < quantity) {
            System.out.println("Not enough shares to sell!");
            return;
        }

        Holding holding = holdings.get(index);

        double profitLoss =
                (stock.getPrice() - holding.getAverageBuyPrice())
                        * quantity;

        double saleAmount = stock.getPrice() * quantity;

        balance += saleAmount;
        realizedProfitLoss += profitLoss;

        holding.removeShares(quantity);

        if (holding.getQuantity() == 0) {
            holdings.remove(index);
        }

        transactions.add(new Transaction(
                "SELL", stock.getSymbol(),
                quantity, stock.getPrice()));

        saveData();

        System.out.println("Stock sold successfully!");

        System.out.printf("Profit/Loss on this sale: Rs. %.2f%n",
                profitLoss);
    }

    public void displayPortfolio() {

        System.out.println("\n===== MY PORTFOLIO =====");

        if (holdings.isEmpty()) {
            System.out.println("No stocks owned.");
        }

        double investmentValue = 0;
        double totalCost = 0;

        for (Holding holding : holdings) {

            Stock stock = holding.getStock();

            int quantity = holding.getQuantity();

            double currentValue =
                    stock.getPrice() * quantity;

            double buyingValue =
                    holding.getAverageBuyPrice() * quantity;

            double profitLoss = currentValue - buyingValue;

            investmentValue += currentValue;
            totalCost += buyingValue;

            System.out.printf(
                    "%s | %s | Quantity: %d | Current Value: Rs. %.2f | P/L: Rs. %.2f%n",
                    stock.getSymbol(),
                    stock.getCompanyName(),
                    quantity,
                    currentValue,
                    profitLoss
            );
        }

        double unrealizedProfitLoss =
                investmentValue - totalCost;

        System.out.printf("Available Balance: Rs. %.2f%n", balance);

        System.out.printf("Portfolio Value: Rs. %.2f%n",
                investmentValue);

        System.out.printf("Unrealized Profit/Loss: Rs. %.2f%n",
                unrealizedProfitLoss);

        System.out.printf("Realized Profit/Loss: Rs. %.2f%n",
                realizedProfitLoss);

        System.out.printf("Total Account Value: Rs. %.2f%n",
                balance + investmentValue);
    }

    public void displayTransactions() {

        System.out.println("\n===== TRANSACTION HISTORY =====");

        if (transactions.isEmpty()) {
            System.out.println("No transactions yet.");
            return;
        }

        for (Transaction transaction : transactions) {
            transaction.displayTransaction();
        }
    }

    public void saveData() {

        try (PrintWriter writer =
                     new PrintWriter(new FileWriter(portfolioFile))) {

            writer.println(balance + "|" + realizedProfitLoss);

            for (Holding holding : holdings) {
                writer.println(
                        holding.getStock().getSymbol() + "|" +
                                holding.getQuantity() + "|" +
                                holding.getAverageBuyPrice()
                );
            }

        } catch (IOException e) {
            System.out.println("Error saving portfolio!");
        }

        try (PrintWriter writer =
                     new PrintWriter(new FileWriter(transactionFile))) {

            for (Transaction transaction : transactions) {
                writer.println(transaction.toFileLine());
            }

        } catch (IOException e) {
            System.out.println("Error saving transactions!");
        }
    }

    public void loadData() {

        File file = new File(portfolioFile);

        if (!file.exists()) {
            return;
        }

        try (BufferedReader reader =
                     new BufferedReader(new FileReader(file))) {

            String line = reader.readLine();

            if (line != null) {
                String[] data = line.split("\\|");

                balance = Double.parseDouble(data[0]);
                realizedProfitLoss = Double.parseDouble(data[1]);
            }

            while ((line = reader.readLine()) != null) {

                String[] data = line.split("\\|");

                Stock stock = findMarketStock(data[0]);

                if (stock != null) {
                    int quantity = Integer.parseInt(data[1]);
                    double averagePrice = Double.parseDouble(data[2]);

                    holdings.add(new Holding(
                            stock, quantity, averagePrice));
                }
            }

        } catch (Exception e) {
            System.out.println("Error loading portfolio data!");
        }

        File transactionData = new File(transactionFile);

        if (!transactionData.exists()) {
            return;
        }

        try (BufferedReader reader =
                     new BufferedReader(new FileReader(transactionData))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split("\\|", 5);

                if (data.length == 5) {
                    transactions.add(new Transaction(
                            data[0],
                            data[1],
                            Integer.parseInt(data[2]),
                            Double.parseDouble(data[3]),
                            data[4]
                    ));
                }
            }

        } catch (Exception e) {
            System.out.println("Error loading transaction history!");
        }
    }
}
