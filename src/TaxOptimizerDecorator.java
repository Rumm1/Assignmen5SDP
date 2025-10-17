public class TaxOptimizerDecorator extends AccountDecorator {

    public TaxOptimizerDecorator(Account account) {
        super(account);
    }
    @Override
    public void open() {
        super.open();
        optimizeTaxes();
    }

    @Override
    public void deposit(double amount) {
        decoratedAccount.deposit(amount);
    }

    @Override
    public void withdraw(double amount) {
        decoratedAccount.withdraw(amount);
    }

    public void optimizeTaxes(){
        System.out.println("Tax optimization enabled for better returns.");
    }
}
