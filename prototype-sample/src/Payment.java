public abstract class Payment implements Prototype<Payment> {
    protected double amount;
    protected String currency;
    protected String recipient;

    public Payment(double amount, String currency, String recipient) {
        this.amount = amount;
        this.currency = currency;
        this.recipient = recipient;
    }

    public abstract Payment clone();

}
