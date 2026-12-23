package exercise_8.Q_3_OrderProcessor;

public class Applepay implements Payment{
    public void  processpayment( double total){
        System.out.println("Charging apple pay wallet : $ "+ total);
    }
}
