package exercise_8.Q_3_OrderProcessor;

public class Database implements OrderRepository{
    public void storeToDatabase(String item){
        System.out.println("Saving "+ item + "to My SQL database....");
    }
}
