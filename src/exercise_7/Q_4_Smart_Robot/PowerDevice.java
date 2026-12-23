package exercise_7.Q_4_Smart_Robot;

public interface PowerDevice {
    abstract void turnOn();
    default  void checkBattery(){
        System.out.println("Battery Status: Good");
    }
}
