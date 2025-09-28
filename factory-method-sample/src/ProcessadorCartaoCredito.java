public class ProcessadorCartaoCredito extends ProcessadorPagamento {

    @Override
    public Pagamento criarPagamento() {
        return new CartaoCreditoPagamento();
    }

}
