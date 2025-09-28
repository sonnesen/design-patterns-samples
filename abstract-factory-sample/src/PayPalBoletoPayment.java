import java.util.logging.Logger;

public class PayPalBoletoPayment implements BoletoPayment {
    private static final Logger logger = Logger.getLogger(PayPalBoletoPayment.class.getName());

    @Override
    public void processPayment(double amount) {
        logger.info("Processando pagamento de R$ " + amount + " via Boleto PayPal");
    }

}
