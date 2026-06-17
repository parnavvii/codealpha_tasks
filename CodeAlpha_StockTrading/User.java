public class User {

    private double balance;
    private int shares;

    public User(double balance) {
        this.balance = balance;
        this.shares = 0;
    }

    public double getBalance() {
        return balance;
    }

    public int getShares() {
        return shares;
    }

    public void buyStock(Stock stock, int quantity) {

        double cost = stock.getPrice() * quantity;

        if (cost <= balance) {
            balance -= cost;
            shares += quantity;
            System.out.println("Stock purchased successfully!");
        } else {
            System.out.println("Insufficient Balance!");
        }
    }

    public void sellStock(Stock stock, int quantity) {

        if (quantity <= shares) {
            shares -= quantity;
            balance += stock.getPrice() * quantity;
            System.out.println("Stock sold successfully!");
        } else {
            System.out.println("Not enough shares!");
        }
    }
}