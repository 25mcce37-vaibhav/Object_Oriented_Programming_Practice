package exercise_9.Q_1_Demo;

public class Engine {
     String type;
    public Engine(String type){
        this.type = type;
    }
}

class Car{
    Engine engine;
    public Car(){
        this.engine = new Engine("V8");
    }
}
//Composition
