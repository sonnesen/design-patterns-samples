public interface PaymentGatewayFactory {
    CreditCardPayment createCreditCardPayment();
    BoletoPayment createBoletoPayment();
    CryptoPayment createCryptoPayment();
}
