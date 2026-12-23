package exercise_8.Q_3_OrderProcessor;

public class paypal implements Payment{
    public void  processpayment(double total){
        System.out.println("Charging paypal:$ "+ total);
    }
}
