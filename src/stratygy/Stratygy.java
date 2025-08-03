
package stratygy;

interface PaymentStrategy {

    void pay(double amount);

}

class CashPayment implements PaymentStrategy {

    @Override
    public void pay(double amount) {
        System.out.println("Rs." + amount + "Paid with Cash.");
    }

}

class CardPayment implements PaymentStrategy {

    @Override
    public void pay(double amount) {
        System.out.println("Rs." + amount + "Paid with Card.");
    }

}

class shoppingCart {

    private PaymentStrategy strategy;

    public void setStrategy(PaymentStrategy strategy) {
        this.strategy = strategy;

    }

    public void checkOut(double amount) {
        strategy.pay(amount);

    }

}

public class Stratygy {

    public static void main(String[] args) {

        shoppingCart cart = new shoppingCart();
        cart.setStrategy(new CardPayment());
        cart.checkOut(1000);

        cart.setStrategy(new CashPayment());
        cart.checkOut(2000);

    }

}
