package lab4.entity;

public abstract class Account {
    private String id;
    private double balance;
    private boolean isBlocked;

    public Account(String id, double balance) {
        this.id = id;
        this.balance = balance;
        this.isBlocked = false;
    }

    public String getId() { return id; }
    public double getBalance() { return balance; }
    public boolean isBlocked() { return isBlocked; }
    public void setBlocked(boolean blocked) { isBlocked = blocked; }
    public abstract String getType();
}
