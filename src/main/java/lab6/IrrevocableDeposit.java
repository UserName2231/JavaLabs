package lab6;

public class IrrevocableDeposit extends AbstractDeposit {
    public IrrevocableDeposit(double amount, String durationType, String currency, double interestRate) {
        super(amount, durationType, currency, interestRate);
    }

    @Override
    public boolean isRevocable() { return false; }

    public void checkPenalty() {
        System.out.println("Досрочное снятие запрещено. Предусмотрен штраф при нарушении условий.");
    }
}