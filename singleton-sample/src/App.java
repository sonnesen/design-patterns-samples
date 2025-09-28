
public class App {
    public static void main(String[] args) throws Exception {
        classic.PaymentLogger classicLogger = classic.PaymentLogger.getInstance();
        classicLogger.log("Classic Singleton Logger");

        eager_init.PaymentLogger eagerLogger = eager_init.PaymentLogger.getInstance();
        eagerLogger.log("Eager Initialization Logger");

        holder.PaymentLogger holderLogger = holder.PaymentLogger.getInstance();
        holderLogger.log("Initialization-on-demand Holder Logger");

        enum_singleton.PaymentLogger enumLogger = enum_singleton.PaymentLogger.INSTANCE;
        enumLogger.log("Enum Singleton Logger");
    }
}
