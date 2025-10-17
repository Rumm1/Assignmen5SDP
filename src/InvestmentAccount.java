public class InvestmentAccount implements Account {
    private double balance = 0.0;

    @Override
    public void open() {
        System.out.println("Investment Account opened.");
    }

    @Override
    public void close() {
        System.out.println("Investment Account closed.");
    }

    @Override
    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited $" + amount + " to Investment Account. Balance: $" + balance);
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdrew $" + amount + " from Investment Account. Balance: $" + balance);
        } else {
            System.out.println("Insufficient funds in Investment Account!");
        }
    }

    public void invest(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Invested $" + amount + " into a fund. Remaining balance: $" + balance);
        } else {
            System.out.println("Not enough funds to invest!");
        }
    }
}
