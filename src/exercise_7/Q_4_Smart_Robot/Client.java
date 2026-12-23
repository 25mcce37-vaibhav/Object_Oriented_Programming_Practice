package exercise_7.Q_4_Smart_Robot;

public class Client {
    public static void main(String[] args){
        AmphibiousCleaner amb = new AmphibiousCleaner() {
            @Override
            public void deepClean() {
                System.out.println("deep clean of the device is processed");
            }

            @Override
            public void turnOn() {
                System.out.println("the device is turned on");
            }

            @Override
            public void connectToWifi() {
                System.out.println("the device is now connected to the Wifi");
            }
            @Override
            public void checkBattery(){
                System.out.println("the Battery is dead");
            }
        };
        amb.deepClean();
        amb.checkBattery();
        amb.connectToWifi();
        amb.turnOn();
        SmartRobotVaccum rb = new SmartRobotVaccum();
        rb.connectToWifi();
        rb.turnOn();
        rb.checkBattery();

    }
}
