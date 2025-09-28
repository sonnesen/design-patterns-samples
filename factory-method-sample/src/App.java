import java.math.BigDecimal;

public class App {

    public static void main(String[] args) throws Exception {
        new ProcessadorBoleto().processar(new BigDecimal("100.00"));
        new ProcessadorPix().processar(new BigDecimal("200.00"));
        new ProcessadorCartaoCredito().processar(new BigDecimal("300.00"));
    }
}
