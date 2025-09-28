import java.util.Objects;

public class ShoppingCart {

    private final PaymentGatewayFactory paymentGatewayFactory;

    public ShoppingCart(PaymentGatewayFactory paymentGatewayFactory) {
        Objects.requireNonNull(paymentGatewayFactory);
        this.paymentGatewayFactory = paymentGatewayFactory;
    }

    public void checkout(final String paymentMethod, double amount) {
        switch (paymentMethod.toLowerCase()) {
            case "creditcard":
                CreditCardPayment creditCardPayment = paymentGatewayFactory.createCreditCardPayment();
                creditCardPayment.processPayment(amount);
                break;
            case "boleto":
                BoletoPayment boletoPayment = paymentGatewayFactory.createBoletoPayment();
                boletoPayment.processPayment(amount);
                break;
            case "crypto":
                CryptoPayment cryptoPayment = paymentGatewayFactory.createCryptoPayment();
                cryptoPayment.processPayment(amount);
                break;
            default:
                throw new IllegalArgumentException("Método de pagamento não suportado: " + paymentMethod);
        }
    }
}
