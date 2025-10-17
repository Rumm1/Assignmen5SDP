public class BankingFacade {
    private Account savings;
    private Account investment;

    public BankingFacade() {
        savings = new RewardPointsDecorator(new InsuranceDecorator(new SavingsAccount()));
        investment = new TaxOptimizerDecorator(new InvestmentAccount());
    }

    public void openAccountWithBenefits() {
        System.out.println("Opening Accounts");
        savings.open();
        investment.open();
    }

    public void dailyOperations() {
        System.out.println("Performing Daily Operations");
        savings.deposit(500);
        savings.withdraw(100);
        ((InvestmentAccount) ((AccountDecorator) investment).decoratedAccount).invest(300);
    }

    public void investWithSAfetyMode() {
        System.out.println(" Opening Investment Account with Safety Mode");
        Account account = new TaxOptimizerDecorator(
                new InsuranceDecorator(
                        new InvestmentAccount()));
        account.open();
    }

    public void closeAccount() {
        System.out.println("Closing Accounts");
        savings.close();
        investment.close();
    }
}
