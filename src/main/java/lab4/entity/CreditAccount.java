package lab4.entity;

public class CreditAccount extends Account {
    private double creditLimit;

    public CreditAccount(String id, double balance, double creditLimit) {
        super(id, balance);
        this.creditLimit = creditLimit;
    }

    public double getCreditLimit() { return creditLimit; }

    @Override
    public String getType() { return "CREDIT"; }
}
