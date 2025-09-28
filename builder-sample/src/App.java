import java.math.BigDecimal;
import java.time.LocalDate;

public class App {
    public static void main(String[] args) throws Exception {
        final var boletoGeneratorC6 = new BoletoGenerator(new C6BoletoBuilder());
        final var boletoC6 = boletoGeneratorC6.buildBoleto("123456789", LocalDate.now(),
                BigDecimal.valueOf(100), "João", "Empresa X");

        final var boletoGeneratorItau = new BoletoGenerator(new ItauBoletoBuilder());
        final var boletoItau = boletoGeneratorItau.buildBoleto("987654321", LocalDate.now(),
                BigDecimal.valueOf(200), "Maria", "Empresa Y");

        System.out.println(boletoC6);
        System.out.println(boletoItau);
    }
}
