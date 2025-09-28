public class PayPalGatewayFactory implements PaymentGatewayFactory {
    @Override
    public CreditCardPayment createCreditCardPayment() {
        return new PayPalCreditCardPayment();
    }

    @Override
    public BoletoPayment createBoletoPayment() {
        return new PayPalBoletoPayment();
    }

    @Override
    public CryptoPayment createCryptoPayment() {
        return new PayPalCryptoPayment();
    }

}
