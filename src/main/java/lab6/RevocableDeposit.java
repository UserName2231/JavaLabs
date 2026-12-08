package lab6;

public class RevocableDeposit extends AbstractDeposit {
    public RevocableDeposit(double amount, String durationType, String currency, double interestRate) {
        super(amount, durationType, currency, interestRate);
    }

    @Override
    public boolean isRevocable() { return true; }

    public void earlyWithdraw() {
        System.out.println("Досрочное снятие средств разрешено. Проценты сохраняются.");
    }
}