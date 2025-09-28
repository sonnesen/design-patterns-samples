import java.time.LocalDate;
import java.util.logging.Logger;

public class BoletoItau implements Boleto {
    private static final Logger LOGGER = Logger.getLogger(BoletoItau.class.getName());

    private final String bareCode;
    private final LocalDate dueDate;
    private final String amount;
    private final String payer;
    private final String payee;

    public BoletoItau(final String bareCode, final LocalDate dueDate, final String amount,
            final String payer, final String payee) {
        LOGGER.info("Creating BoletoItau");
        this.bareCode = bareCode;
        this.dueDate = dueDate;
        this.amount = amount;
        this.payer = payer;
        this.payee = payee;
    }

    @Override
    public String getBareCode() {
        return bareCode;
    }

    @Override
    public LocalDate getDueDate() {
        return dueDate;
    }

    @Override
    public String getAmount() {
        return amount;
    }

    @Override
    public String getPayer() {
        return payer;
    }

    @Override
    public String getPayee() {
        return payee;
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append("BoletoItau [bareCode=");
        builder.append(bareCode);
        builder.append(", dueDate=");
        builder.append(dueDate);
        builder.append(", amount=");
        builder.append(amount);
        builder.append(", payer=");
        builder.append(payer);
        builder.append(", payee=");
        builder.append(payee);
        builder.append("]");
        return builder.toString();
    }



}
