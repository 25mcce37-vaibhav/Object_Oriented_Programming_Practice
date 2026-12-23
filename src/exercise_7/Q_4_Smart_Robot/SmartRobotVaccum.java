package exercise_7.Q_4_Smart_Robot;

public class SmartRobotVaccum implements PowerDevice, SmartDevice{
    public void turnOn(){
        System.out.println("the device is turned on ");
    }
    public void connectToWifi(){
        System.out.println("Device is connected to wifi ");
    }
}
