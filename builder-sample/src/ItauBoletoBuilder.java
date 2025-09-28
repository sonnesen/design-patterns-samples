import java.math.BigDecimal;
import java.time.LocalDate;

public class ItauBoletoBuilder implements BoletoBuilder {
    private String bareCode;
    private LocalDate dueDate;
    private BigDecimal amount;
    private String payer;
    private String payee;

    @Override
    public BoletoBuilder withBareCode(final String bareCode) {
        this.bareCode = bareCode;
        return this;
    }

    @Override
    public BoletoBuilder withDueDate(final LocalDate dueDate) {
        this.dueDate = dueDate;
        return this;
    }

    @Override
    public BoletoBuilder withAmount(final BigDecimal amount) {
        this.amount = amount;
        return this;
    }

    @Override
    public BoletoBuilder withPayer(final String payer) {
        this.payer = payer;
        return this;
    }

    @Override
    public BoletoBuilder withPayee(final String payee) {
        this.payee = payee;
        return this;
    }

    @Override
    public Boleto build() {
        return new BoletoItau(bareCode, dueDate, amount.toString(), payer, payee);
    }

}
