import java.util.Scanner;

public class StockTradingPlatform {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Stock stock = new Stock("CodeAlpha Ltd", 250.50);

        User user = new User(10000);

        int choice;

        do {

            System.out.println("\n===== STOCK TRADING PLATFORM =====");
            System.out.println("1. View Stock");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. View Portfolio");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("\nStock Name : " + stock.getName());
                    System.out.println("Current Price : ₹" + stock.getPrice());
                    break;

                case 2:
                    System.out.print("Enter quantity to buy: ");
                    int buy = sc.nextInt();
                    user.buyStock(stock, buy);
                    break;

                case 3:
                    System.out.print("Enter quantity to sell: ");
                    int sell = sc.nextInt();
                    user.sellStock(stock, sell);
                    break;

                case 4:
                    System.out.println("\n===== Portfolio =====");
                    System.out.println("Balance : ₹" + user.getBalance());
                    System.out.println("Shares Owned : " + user.getShares());
                    System.out.println("Portfolio Value : ₹"
                            + (user.getShares() * stock.getPrice()));
                    break;

                case 5:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid Choice!");

            }

        } while (choice != 5);

        sc.close();
    }
}