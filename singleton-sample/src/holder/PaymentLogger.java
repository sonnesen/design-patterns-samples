package holder;

public class PaymentLogger {
    private PaymentLogger() {
    }

    private static class Holder {
        private static final PaymentLogger INSTANCE = new PaymentLogger();
    }

    public static PaymentLogger getInstance() {
        return Holder.INSTANCE;
    }

    public void log(final String message) {
        System.out.println("Payment Log: " + message);
    }
}
