package behavioral.strategy.example1;

public class Main {
    public static void main(String[] args) {
        ShoppingCart shoppingCart = new ShoppingCart();

        shoppingCart.setPaymentStrategy(
                new CreditCardPayment(
                        "Rafael Mindesu",
                        "1234567890"
                )
        );

        shoppingCart.checkout(100);

        shoppingCart.setPaymentStrategy(new PayPalPayment(
                "rafaelmindesu@example.com"));

        shoppingCart.checkout(200);
    }
}
