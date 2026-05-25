package B2;

public class CreditCardPayment extends Payment implements Refundable {
    public CreditCardPayment(double amount) {
        super(amount);
    }
    @Override
    public void refund() {
        System.out.println("Refunding " + getAmount() + " to credit card.");
    }

    @Override
    public void pay() {
        System.out.println("Paying " + getAmount() + " with credit card.");
    }
}
