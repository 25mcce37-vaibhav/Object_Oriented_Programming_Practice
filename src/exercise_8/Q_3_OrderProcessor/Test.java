package exercise_8.Q_3_OrderProcessor;

public class Test {
    public static void main(String[] args){
        Payment pp = new CreditCardProcessor();
        Payment ap = new Applepay();
        Payment bn = new bitcoin("cninianimiacai");
        Payment payp = new paypal();
        PricingCalculator pc = new PricingCalculator();
        Sendemail sm = new Sendemail();
        OrderRepository Or = new Database();

        OrderService Os = new OrderService(pp,Or,sm,pc);
        String item = "macbook";
        String email = "vaibhav@gmail.com";
        int quantity = 232;
        double price = 123.00;
        Os.processOrder(item,email,quantity,price);
    }
}
