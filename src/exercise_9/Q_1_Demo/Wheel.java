package exercise_9.Q_1_Demo;

public class Wheel {
    int size;
    public Wheel(int size){
        this.size = size;
    }
}

class Bicycle{
    Wheel frontwheel;
    public Bicycle(Wheel frontwheel){
        this.frontwheel = frontwheel;
    }
}
//Aggregation
