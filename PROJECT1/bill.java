package billing;
import model.Order;
import payment.Payment;
public class Bill {
    private int billId;
    private Order order;
    private Payment payment;
    public Bill(int billId, Order order) {
        this.billId = billId;
        this.order = order;
    }
    public double getBillAmount() {
        return order.calculateTotal();
    }
    public void makePayment(Payment payment) {
        this.payment = payment;
        payment.pay(getBillAmount());
    }
    public void printBill() {
        System.out.println("\n===== BILL =====");
        System.out.println("Bill ID: " + billId);
        System.out.println("Amount: ₹" + getBillAmount());
        if (payment != null) {
            System.out.println("Payment completed.");
        } else {
            System.out.println("Payment pending.");
        }
        System.out.println("================");
    }
}