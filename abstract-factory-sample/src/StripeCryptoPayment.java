import java.util.logging.Logger;

public class StripeCryptoPayment implements CryptoPayment {
    private static final Logger logger = Logger.getLogger(StripeCryptoPayment.class.getName());

    @Override
    public void processPayment(double amount) {
        logger.info("Processando pagamento de R$ " + amount + " via Crypto Stripe");
    }

}
