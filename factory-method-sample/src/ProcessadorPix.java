public class ProcessadorPix extends ProcessadorPagamento {

    @Override
    public Pagamento criarPagamento() {
        return new PixPagamento();
    }

}
