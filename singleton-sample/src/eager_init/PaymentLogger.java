package eager_init;

public class PaymentLogger {
    private static final PaymentLogger instance = new PaymentLogger();

    private PaymentLogger() {
    }

    public static PaymentLogger getInstance() {
        return instance;
    }

    public void log(final String message) {
        System.out.println("Payment Log: " + message);
    }
}
