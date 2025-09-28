import java.math.BigDecimal;
import java.util.logging.Logger;

public class CartaoCreditoPagamento implements Pagamento {

    private static final Logger logger = Logger.getLogger(CartaoCreditoPagamento.class.getName());

    @Override
    public void processar(final BigDecimal valor) {
        logger.info("Processando pagamento com cartão de crédito: " + valor);
        // Lógica de processamento do pagamento com cartão de crédito
        logger.info("Pagamento com cartão de crédito processado com sucesso!");
    }
}
