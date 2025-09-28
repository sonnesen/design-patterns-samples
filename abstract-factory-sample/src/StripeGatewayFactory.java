public class StripeGatewayFactory implements PaymentGatewayFactory {
    @Override
    public CreditCardPayment createCreditCardPayment() {
        return new StripeCreditCardPayment();
    }

    @Override
    public BoletoPayment createBoletoPayment() {
        return new StripeBoletoPayment();
    }

    @Override
    public CryptoPayment createCryptoPayment() {
        return new StripeCryptoPayment();
    }

}
