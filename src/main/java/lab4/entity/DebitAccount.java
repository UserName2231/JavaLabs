package lab4.entity;

public class DebitAccount extends Account {
    private double interestRate;

    public DebitAccount(String id, double balance, double interestRate) {
        super(id, balance);
        this.interestRate = interestRate;
    }

    public double getInterestRate() { return interestRate; }

    @Override
    public String getType() { return "DEBIT"; }
}
