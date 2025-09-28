import java.math.BigDecimal;
import java.util.logging.Logger;

public class PixPagamento implements Pagamento {

    private static final Logger logger = Logger.getLogger(PixPagamento.class.getName());

    @Override
    public void processar(final BigDecimal valor) {
        logger.info("Processando pagamento via Pix: " + valor);
        // Lógica de processamento do pagamento via Pix
        logger.info("Pagamento via Pix processado com sucesso!");
    }

}
