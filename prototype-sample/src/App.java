public class App {
    public static void main(String[] args) throws Exception {
        final Payment creditCardPayment = new CreditCardPayment(100.0, "USD", "John Doe", "1234-5678-9012-3456", 3);
        final Payment pixPayment = new PixPayment(50.0, "BRL", "Jane Doe", "jane.doe@example.com");

        final Payment clonedCreditCardPayment = creditCardPayment.clone();
        final Payment clonedPixPayment = pixPayment.clone();

        System.out.println("Original CreditCardPayment: " + creditCardPayment);
        System.out.println("Cloned CreditCardPayment: " + clonedCreditCardPayment);

        System.out.println("Original PixPayment: " + pixPayment);
        System.out.println("Cloned PixPayment: " + clonedPixPayment);
    }
}
