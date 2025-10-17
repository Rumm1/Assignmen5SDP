public abstract class AccountDecorator implements Account {
    protected Account decoratedAccount;

    public AccountDecorator(Account account) {
        this.decoratedAccount = account;
    }

    @Override
    public void open(){
        this.decoratedAccount.open();
    }

    @Override
    public void close(){
        this.decoratedAccount.close();
    }
}
