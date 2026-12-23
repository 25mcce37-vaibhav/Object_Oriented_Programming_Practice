package exercise_8.Q_3_OrderProcessor;

public class OrderService {
    private Payment  paymentProcessor;
    private OrderRepository or;
    private Sendmail Sm;
    private PricingCalculator pc;
    OrderService(Payment pp, OrderRepository or, Sendmail sm, PricingCalculator pc){
        this.paymentProcessor = pp;
        this.or = or;
        this.Sm = sm;
        this.pc = pc ;
    }

    public void processOrder(String item , String email, int quantity , double price ){
        if(item == null || item.trim().isEmpty() || email == null || email.trim().isEmpty()){
            throw new IllegalArgumentException("item and email cannot be empty");
        }
        double total = pc.calculateTotal(price,quantity);
        System.out.println("final order amount:Rs.  "+ total);

        paymentProcessor.processpayment(total);
        or.storeToDatabase(item);
        Sm.SendMail(email);
    }

}
