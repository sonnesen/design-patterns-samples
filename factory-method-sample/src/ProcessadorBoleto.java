public class ProcessadorBoleto extends ProcessadorPagamento {

    @Override
    public Pagamento criarPagamento() {
        return new BoletoPagamento();
    }
}
