package exercise_7.Q_3_Smart_Home;

public class SmartHouse {
    private String houseName;
    private int currentTemperature;
    public SmartHouse(String hn , int ct){
        this.currentTemperature = ct;
        this.houseName = hn;
    }
    public int get_currentTemperature(){
        return this.currentTemperature;
    }
    public String get_houseName(){
        return this.houseName;
    }
    public void set_name(String name) {
        this.houseName = name;
    }
    public void set_temp(int currentTemperature){
        this.currentTemperature = currentTemperature;
    }
    class SmartThermostat{
        public void adjust_temp(int target_temp){
            System.out.println("House name " + houseName + "current changed from " + currentTemperature + "C to " + target_temp + "C ");
            currentTemperature = target_temp;
        }
    }
}
