package exercise_8.Q_3_OrderProcessor;

public class bitcoin implements Payment{
    String walletid;
    public bitcoin(String wid){
        this.walletid = wid;
    }

    public void  processpayment( double total){
        System.out.println("Charging bitcoin wallet id- " + walletid+ " is : $ "+ total);
    }
}
