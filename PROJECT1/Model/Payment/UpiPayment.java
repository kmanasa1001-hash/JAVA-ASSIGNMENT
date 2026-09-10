ackage payment;
public class UpiPayment extends Payment {
    public UpiPayment(double amount) {
        super(amount);
    }
    @Override
    public void pay(double amount) {
        System.out.println("Payment Method: UPI");
        System.out.println("Paid ₹" + amount + " using UPI.");
    }
}
