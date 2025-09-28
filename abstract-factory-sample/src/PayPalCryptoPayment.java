import java.util.logging.Logger;

public class PayPalCryptoPayment implements CryptoPayment {
    private static final Logger logger = Logger.getLogger(PayPalCryptoPayment.class.getName());

    @Override
    public void processPayment(double amount) {
        logger.info("Processando pagamento de R$ " + amount + " via Crypto PayPal");
    }

}
