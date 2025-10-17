public class RewardPointsDecorator extends AccountDecorator{

    public RewardPointsDecorator(Account account) {
        super(account);

    }

    @Override
    public void open(){
        super.open();
        addRewardPointsSystem();
    }

    @Override
    public void deposit(double amount) {
        decoratedAccount.deposit(amount);
    }

    @Override
    public void withdraw(double amount) {
        decoratedAccount.withdraw(amount);
    }

    public void addRewardPointsSystem(){
        System.out.println("Adding Reward Points System");
    }
}
