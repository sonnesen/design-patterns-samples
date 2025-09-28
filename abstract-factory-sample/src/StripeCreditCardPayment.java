import java.util.logging.Logger;

public class StripeCreditCardPayment implements CreditCardPayment {
    private static final Logger logger = Logger.getLogger(StripeCreditCardPayment.class.getName());

    @Override
    public void processPayment(double amount) {
        logger.info("Processando pagamento de R$ " + amount + " com cartão de crédito via Stripe");
    }

}
