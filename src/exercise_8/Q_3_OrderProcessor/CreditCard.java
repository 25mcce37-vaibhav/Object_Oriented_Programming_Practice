package exercise_8.Q_3_OrderProcessor;

public class CreditCard implements Payment{
    public void  processpayment(double total){
        System.out.println("Charging credit card: $ "+ total);
    }
}
