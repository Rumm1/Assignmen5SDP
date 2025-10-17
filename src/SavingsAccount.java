public class SavingsAccount implements Account {
    private double balance = 0.0;
    @Override
    public void open() {
        System.out.println("Savings Account opened.");
    }

    @Override
    public void close() {
        System.out.println("Savings Account closed.");
    }

    @Override
    public void deposit(double amount){
        balance+=amount;
        System.out.println("Deposited $" + amount + " to Savings Account. Balance: $" + balance);
    }

    public void withdraw(double amount){
        if (amount<=balance){
            balance-=amount;
            System.out.println("Withdrew $" + amount + ". Balance: $" + balance);
        }else {
            System.out.println("Insufficient Funds. Balance: $" + balance);
        }
    }

}
