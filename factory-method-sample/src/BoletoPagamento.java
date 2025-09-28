import java.math.BigDecimal;
import java.util.logging.Logger;

public class BoletoPagamento implements Pagamento {

    private static final Logger logger = Logger.getLogger(BoletoPagamento.class.getName());

    @Override
    public void processar(final BigDecimal valor) {
        logger.info("Processando pagamento com boleto: " + valor);
        // Lógica de processamento do pagamento com boleto
        logger.info("Pagamento com boleto processado com sucesso!");
    }

}
