package enum_singleton;

public enum PaymentLogger {
    INSTANCE;

    public void log(final String message) {
        System.out.println("Payment Log: " + message);
    }
}
