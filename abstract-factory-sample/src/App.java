import java.util.logging.Logger;

public class App {
    private static final Logger logger = Logger.getLogger(App.class.getName());

    public static void main(String[] args) throws Exception {
        logger.info("Iniciando aplicação de pagamento via PayPal");

        PaymentGatewayFactory payPalGatewayFactory = new PayPalGatewayFactory();
        ShoppingCart payPalCart = new ShoppingCart(payPalGatewayFactory);
        payPalCart.checkout("creditcard", 100.0);
        payPalCart.checkout("boleto", 150.0);
        payPalCart.checkout("crypto", 200.0);

        logger.info("Iniciando aplicação de pagamento via Stripe");
        PaymentGatewayFactory stripeGatewayFactory = new StripeGatewayFactory();
        ShoppingCart stripeCart = new ShoppingCart(stripeGatewayFactory);
        stripeCart.checkout("creditcard", 1000.0);
        stripeCart.checkout("boleto", 250.0);
        stripeCart.checkout("crypto", 50.0);
    }
}
