import java.math.BigDecimal;
import java.time.LocalDate;

public interface BoletoBuilder {
    BoletoBuilder withBareCode(final String bareCode);
    BoletoBuilder withDueDate(final LocalDate dueDate);
    BoletoBuilder withAmount(final BigDecimal amount);
    BoletoBuilder withPayer(final String payer);
    BoletoBuilder withPayee(final String payee);
    Boleto build();
}
