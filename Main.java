
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    static ArrayList<Stock> market = new ArrayList<>();

    static Portfolio portfolio;

    public static void initializeMarket() {

        market.add(new Stock("TCS", "Tata Consultancy", 3500));
        market.add(new Stock("INFY", "Infosys", 1800));
        market.add(new Stock("RELIANCE", "Reliance", 2900));
        market.add(new Stock("HDFCBANK", "HDFC Bank", 1700));
        market.add(new Stock("WIPRO", "Wipro", 550));
    }

    public static void displayMarket() {

        System.out.println("\n===== STOCK MARKET =====");

        System.out.printf("%-10s %-20s %s%n",
                "Symbol", "Company", "Price");

        for (Stock stock : market) {
            stock.displayStock();
        }
    }

    public static Stock findStock(String symbol) {

        for (Stock stock : market) {
            if (stock.getSymbol().equalsIgnoreCase(symbol)) {
                return stock;
            }
        }

        return null;
    }

    public static int readInteger(String message) {

        while (true) {

            System.out.print(message);

            try {
                return Integer.parseInt(sc.nextLine().trim());

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number!");
            }
        }
    }

    public static void buyShares() {

        displayMarket();

        System.out.print("Enter stock symbol: ");
        String symbol = sc.nextLine().trim();

        Stock stock = findStock(symbol);

        if (stock == null) {
            System.out.println("Stock not found!");
            return;
        }

        int quantity = readInteger("Enter quantity: ");

        portfolio.buyStock(stock, quantity);
    }

    public static void sellShares() {

        portfolio.displayPortfolio();

        System.out.print("Enter stock symbol: ");
        String symbol = sc.nextLine().trim();

        Stock stock = findStock(symbol);

        if (stock == null) {
            System.out.println("Stock not found!");
            return;
        }

        int quantity = readInteger("Enter quantity: ");

        portfolio.sellStock(stock, quantity);
    }

    public static void main(String[] args) {

        initializeMarket();

        portfolio = new Portfolio(market);

        System.out.println("\nWelcome to Stock Trading Platform!");

        int choice;

        do {

            System.out.println("\n===== STOCK TRADING PLATFORM =====");

            System.out.println("1. Display Stock Market");
            System.out.println("2. Buy Shares");
            System.out.println("3. Sell Shares");
            System.out.println("4. View Portfolio");
            System.out.println("5. View Transaction History");
            System.out.println("6. Check Balance");
            System.out.println("7. View Profit/Loss");
            System.out.println("8. Exit");

            choice = readInteger("Enter your choice: ");

            switch (choice) {

                case 1:
                    displayMarket();
                    break;

                case 2:
                    buyShares();
                    break;

                case 3:
                    sellShares();
                    break;

                case 4:
                    portfolio.displayPortfolio();
                    break;

                case 5:
                    portfolio.displayTransactions();
                    break;

                case 6:
                    System.out.printf(
                            "Available Balance: Rs. %.2f%n",
                            portfolio.getBalance());
                    break;

                case 7:
                    portfolio.displayPortfolio();
                    break;

                case 8:
                    portfolio.saveData();
                    System.out.println(
                            "Data saved successfully!");
                    System.out.println(
                            "Thank you for using Stock Trading Platform!");
                    break;

                default:
                    System.out.println(
                            "Invalid choice! Please try again.");
            }

        } while (choice != 8);

        sc.close();
    }
}
