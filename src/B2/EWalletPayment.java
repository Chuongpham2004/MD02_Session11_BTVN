package B2;

public class EWalletPayment extends Payment implements Refundable {
    public EWalletPayment(double amount) {
        super(amount);
    }

    @Override
    public void refund() {
        System.out.println("Refunding " + getAmount() + " to e-wallet.");
    }

    @Override
    public void pay() {
        System.out.println("Paying " + getAmount() + " with e-wallet.");
    }

}
