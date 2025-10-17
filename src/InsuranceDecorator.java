public class InsuranceDecorator extends AccountDecorator {

    public InsuranceDecorator(Account account) {
        super(account);
    }

    @Override
    public void open(){
        super.open();
        addInsurence();
    }
    @Override
    public void deposit(double amount) {
        decoratedAccount.deposit(amount);
    }

    @Override
    public void withdraw(double amount) {
        decoratedAccount.withdraw(amount);
    }

    private void addInsurence(){
        System.out.println("Insurence added to the account.");
    }
}
