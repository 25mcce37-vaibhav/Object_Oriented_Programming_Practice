package exercise_7.Q_3_Smart_Home;

public class Client {
    public static void main(String[] args){
        SmartHouse a = new SmartHouse("vaibhav", 23);
        System.out.println("this is the current temp: " + a.get_currentTemperature());
        System.out.println("this is the house name : " + a.get_houseName());

        SmartHouse.SmartThermostat b = a.new SmartThermostat();
        System.out.println("this is the  temp before changing: " + a.get_currentTemperature());
        b.adjust_temp(45);
        System.out.println("this is the current temp: " + a.get_currentTemperature());

    }
}
