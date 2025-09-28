public class CreditCardPayment extends Payment {
    private String cardNumber;
    private int installments;

    public CreditCardPayment(double amount, String currency, String recipient, String cardNumber, int installments) {
        super(amount, currency, recipient);
        this.cardNumber = cardNumber;
        this.installments = installments;
    }

    @Override
    public Payment clone() {
        return new CreditCardPayment(this.amount,
                                     this.currency,
                                     this.recipient,
                                     this.cardNumber,
                                     this.installments);
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append("CreditCardPayment [cardNumber=");
        builder.append(cardNumber);
        builder.append(", installments=");
        builder.append(installments);
        builder.append(", amount=");
        builder.append(amount);
        builder.append(", currency=");
        builder.append(currency);
        builder.append(", recipient=");
        builder.append(recipient);
        builder.append("]");
        return builder.toString();
    }

}
