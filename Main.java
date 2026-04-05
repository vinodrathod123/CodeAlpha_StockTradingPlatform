import java.util.*;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        User user = new User("Vinod", 10000);
        Portfolio portfolio = new Portfolio();

        ArrayList<Stock> market = new ArrayList<>();
        market.add(new Stock("TCS", 3500));
        market.add(new Stock("INFY", 1500));
        market.add(new Stock("RELIANCE", 2800));

        while (true) {
            System.out.println("\n1. View Market");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. View Portfolio");
            System.out.println("5. Exit");

            int choice = getValidInt(sc, "Enter your choice: ");

            switch (choice) {
                case 1:
                    showMarket(market);
                    break;

                case 2:
                    buyStock(sc, user, portfolio, market);
                    break;

                case 3:
                    sellStock(sc, user, portfolio, market);
                    break;

                case 4:
                    portfolio.displayPortfolio();
                    System.out.println("Balance: " + user.getBalance());
                    break;

                case 5:
                    System.out.println("Exiting...");
                    System.exit(0);

                default:
                    System.out.println("❌ Invalid choice. Try again.");
            }
        }
    }

    // ✅ Safe Integer Input
    public static int getValidInt(Scanner sc, String msg) {
        while (true) {
            System.out.print(msg);
            try {
                int value = sc.nextInt();
                sc.nextLine(); // clear buffer
                return value;
            } catch (InputMismatchException e) {
                System.out.println("❌ Invalid input! Enter numbers only.");
                sc.nextLine(); // clear wrong input
            }
        }
    }

    // ✅ Safe String Input
    public static String getValidString(Scanner sc, String msg) {
        while (true) {
            System.out.print(msg);
            String input = sc.nextLine().trim();

            if (input.isEmpty()) {
                System.out.println("❌ Input cannot be empty.");
            } else {
                return input.toUpperCase();
            }
        }
    }

    // ✅ Show Market
    public static void showMarket(ArrayList<Stock> market) {
        System.out.println("\n--- Market Data ---");
        for (Stock s : market) {
            System.out.println(s.getSymbol() + " : " + s.getPrice());
        }
    }

    // ✅ Buy Stock
    public static void buyStock(Scanner sc, User user, Portfolio portfolio, ArrayList<Stock> market) {
        String symbol = getValidString(sc, "Enter stock symbol: ");
        int qty = getValidInt(sc, "Enter quantity: ");

        for (Stock s : market) {
            if (s.getSymbol().equalsIgnoreCase(symbol)) {
                double cost = s.getPrice() * qty;

                if (user.withdraw(cost)) {
                    portfolio.buyStock(symbol, qty);
                    System.out.println("✅ Stock bought successfully!");
                } else {
                    System.out.println("❌ Insufficient balance!");
                }
                return;
            }
        }

        System.out.println("❌ Stock not found!");
    }

    // ✅ Sell Stock
    public static void sellStock(Scanner sc, User user, Portfolio portfolio, ArrayList<Stock> market) {
        String symbol = getValidString(sc, "Enter stock symbol: ");
        int qty = getValidInt(sc, "Enter quantity: ");

        for (Stock s : market) {
            if (s.getSymbol().equalsIgnoreCase(symbol)) {
                if (portfolio.sellStock(symbol, qty)) {
                    double amount = s.getPrice() * qty;
                    user.deposit(amount);
                    System.out.println("✅ Stock sold!");
                } else {
                    System.out.println("❌ Not enough stock!");
                }
                return;
            }
        }

        System.out.println("❌ Stock not found!");
    }
}