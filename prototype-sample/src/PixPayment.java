public class PixPayment extends Payment {
    private String pixKey;

    public PixPayment(double amount, String currency, String recipient, String pixKey) {
        super(amount, currency, recipient);
        this.pixKey = pixKey;
    }

    @Override
    public Payment clone() {
        return new PixPayment(this.amount,
                              this.currency,
                              this.recipient,
                              this.pixKey);
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append("PixPayment [pixKey=");
        builder.append(pixKey);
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
