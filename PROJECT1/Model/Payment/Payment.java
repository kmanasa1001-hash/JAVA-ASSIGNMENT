package payment;
public abstract class Payment implements Payable {
    protected double amount;
    public Payment(double amount) {
        this.amount = amount;
    }
    public double getAmount() {
        return amount;
    }
    public void displayAmount() {
        System.out.println("Payment Amount: ₹" + amount);
    }
    @Override
    public abstract void pay(double amount);
}