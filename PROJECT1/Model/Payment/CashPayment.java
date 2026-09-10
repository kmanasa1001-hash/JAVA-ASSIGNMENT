package payment;
public class CashPayment extends Payment {
    public CashPayment(double amount) {
        super(amount);
    }
    @Override
    public void pay(double amount) {
        System.out.println("Payment Method: Cash");
        System.out.println("Paid ₹" + amount + " in cash.");
    }
}
