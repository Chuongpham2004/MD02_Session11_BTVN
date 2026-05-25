package B2;

public class CashPayment extends Payment{
    @Override
    public void pay() {
        System.out.println("Paying " + getAmount() + " in cash.");
    }

    public CashPayment(double amount) {
        super(amount);
    }


}
