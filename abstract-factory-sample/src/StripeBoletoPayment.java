import java.util.logging.Logger;

public class StripeBoletoPayment implements BoletoPayment {
    private static final Logger logger = Logger.getLogger(StripeBoletoPayment.class.getName());

    @Override
    public void processPayment(double amount) {
        logger.info("Processando pagamento de R$ " + amount + " via Boleto Stripe");
    }

}
