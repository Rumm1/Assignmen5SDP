public class Main {
    public static void main(String[] args) {
        BankingFacade bankingFacade = new BankingFacade();
        bankingFacade.openAccountWithBenefits();
        bankingFacade.investWithSAfetyMode();
        bankingFacade.closeAccount();
        bankingFacade.dailyOperations();
    }
}