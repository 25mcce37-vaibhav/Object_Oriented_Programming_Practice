package exercise_8.Q_1_Demo;


abstract class payment_processor{
    public abstract void processPayment(double amount);
}

class CreditCardPaymentProcessor extends payment_processor{
    @Override
    public void processPayment(double amount){
        System.out.println("Processing  credit card payment of $ " + amount);
    }
}

class PaypalPaymentProcessor extends payment_processor{
    @Override
    public void processPayment(double amount){
        System.out.println("processing paypal payment of $ " + amount);
    }
}


public class open_closed {
    public static void processPayment(payment_processor p1, double amount){
        p1.processPayment(amount);
    }

    public static void main(String[] args){
        CreditCardPaymentProcessor p1 = new CreditCardPaymentProcessor();
        PaypalPaymentProcessor p2 = new PaypalPaymentProcessor();
        processPayment(p1,1000);
        processPayment(p2,2000);
    }
}
