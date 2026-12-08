package lab6;

public interface Deposit {
    String getDurationType();
    void setDurationType(String durationType);
    boolean isRevocable();
    double calculateInterest();
    String getCurrency();
    double getAmount();
}