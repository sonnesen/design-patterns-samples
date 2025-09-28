package classic;
public class PaymentLogger {
    private static PaymentLogger instance;

    private PaymentLogger() {
    }

    public static synchronized PaymentLogger getInstance() {
        if (instance == null) {
            instance = new PaymentLogger();
        }
        return instance;
    }

    public void log(final String message) {
        System.out.println("Payment Log: " + message);
    }
}
