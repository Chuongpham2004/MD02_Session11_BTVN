package B2;

public class Main {
    public static Payment[] payments = new Payment[3];
    public static void main(String[] args) {
        payments[0] = new CashPayment(100);
        payments[1] = new CreditCardPayment(200);
        payments[2] = new EWalletPayment(300);

        for(Payment payment : payments) {
            payment.pay();
            if (payment instanceof Refundable) {
                ((Refundable) payment).refund();
            }
             System.out.println();
        }
    }
}
