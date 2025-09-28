import java.math.BigDecimal;

public abstract class ProcessadorPagamento {

    public abstract Pagamento criarPagamento();

    public void processar(final BigDecimal valor) {
        final var pagamento = criarPagamento();
        pagamento.processar(valor);
    }
}
