import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Objects;

public class BoletoGenerator {
    private final BoletoBuilder builder;

    public BoletoGenerator(final BoletoBuilder builder) {
        Objects.requireNonNull(builder);
        this.builder = builder;
    }

    public Boleto buildBoleto(final String bareCode,
                              final LocalDate dueDate,
                              final BigDecimal amount,
                              final String payer,
                              final String payee) {
        return builder
            .withBareCode(bareCode)
            .withDueDate(dueDate)
            .withAmount(amount)
            .withPayer(payer)
            .withPayee(payee)
            .build();
    }
}
