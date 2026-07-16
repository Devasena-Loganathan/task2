import java.util.ArrayList;
import java.util.Scanner;


class Stock {
    String name;
    double price;

    Stock(String name, double price) {
        this.name = name;
        this.price = price;
    }
}


class Transaction {
    String stockName;
    int quantity;
    String type;

    Transaction(String stockName, int quantity, String type) {
        this.stockName = stockName;
        this.quantity = quantity;
        this.type = type;
    }
}

class Portfolio {
    ArrayList<Transaction> transactions = new ArrayList<>();
    double balance = 100000; // Initial balance

    void buyStock(Stock stock, int qty) {
        double cost = stock.price * qty;

        if (cost <= balance) {
            balance -= cost;
            transactions.add(new Transaction(stock.name, qty, "BUY"));
            System.out.println("Stock Purchased Successfully.");
        } else {
            System.out.println("Insufficient Balance.");
        }
    }

    void sellStock(Stock stock, int qty) {
        double amount = stock.price * qty;
        balance += amount;
        transactions.add(new Transaction(stock.name, qty, "SELL"));
        System.out.println("Stock Sold Successfully.");
    }

    void showPortfolio() {
        System.out.println("\n========== PORTFOLIO ==========");

        if (transactions.size() == 0) {
            System.out.println("No Transactions.");
        } else {
            for (Transaction t : transactions) {
                System.out.println(t.type + " | " + t.stockName + " | Quantity: " + t.quantity);
            }
        }

        System.out.println("Available Balance: ₹" + balance);
    }
}

public class StockTradingPlatform {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Stock> market = new ArrayList<>();

        market.add(new Stock("TCS", 3500));
        market.add(new Stock("Infosys", 1600));
        market.add(new Stock("Reliance", 2800));
        market.add(new Stock("HDFC Bank", 1700));

        Portfolio portfolio = new Portfolio();

        while (true) {

            System.out.println("\n====== STOCK TRADING PLATFORM ======");
            System.out.println("1. View Market");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. View Portfolio");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("\n------ MARKET DATA ------");
                    for (int i = 0; i < market.size(); i++) {
                        System.out.println((i + 1) + ". " +
                                market.get(i).name +
                                " - ₹" +
                                market.get(i).price);
                    }
                    break;

                case 2:
                    System.out.print("Enter Stock Number: ");
                    int buyIndex = sc.nextInt() - 1;

                    System.out.print("Enter Quantity: ");
                    int buyQty = sc.nextInt();

                    portfolio.buyStock(market.get(buyIndex), buyQty);
                    break;

                case 3:
                    System.out.print("Enter Stock Number: ");
                    int sellIndex = sc.nextInt() - 1;

                    System.out.print("Enter Quantity: ");
                    int sellQty = sc.nextInt();

                    portfolio.sellStock(market.get(sellIndex), sellQty);
                    break;

                case 4:
                    portfolio.showPortfolio();
                    break;

                case 5:
                    System.out.println("Thank You!");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice.");
            }
        }
    }
}