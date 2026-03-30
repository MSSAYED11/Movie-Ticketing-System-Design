package strategy;

public class CardPayment implements PaymentStrategy {

    public void pay(double amount) {
        System.out.println("Paid via Card: " + amount);
    }
}