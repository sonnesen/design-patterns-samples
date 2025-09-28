import java.time.LocalDate;

public interface Boleto {
    String getBareCode();
    LocalDate getDueDate();
    String getAmount();
    String getPayer();
    String getPayee();
}
