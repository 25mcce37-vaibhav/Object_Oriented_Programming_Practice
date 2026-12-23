package exercise_9.Q_1_Demo;
class vehicle{
    protected String brand;
}
class car extends vehicle{
    private int numberOfDoors;
}
//Generalization

interface Drivable{
    void accelerate();
}
class Tesla implements Drivable{
    @Override
    public void accelerate(){
        System.out.println("Accelerating silently... ");
    }
}
//realization

public class Generalization {
}
