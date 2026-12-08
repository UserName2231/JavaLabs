package lab6;

public abstract class AbstractDeposit implements Deposit {
    protected double amount;
    protected String durationType;
    protected String currency;
    protected double interestRate;

    public AbstractDeposit(double amount, String durationType, String currency, double interestRate) {
        this.amount = amount;
        this.durationType = durationType;
        this.currency = currency;
        this.interestRate = interestRate;
    }

    @Override
    public String getDurationType() { return durationType; }

    @Override
    public void setDurationType(String durationType) { this.durationType = durationType; }

    @Override
    public double calculateInterest() { return amount * interestRate; }

    @Override
    public String getCurrency() { return currency; }

    @Override
    public double getAmount() { return amount; }
}