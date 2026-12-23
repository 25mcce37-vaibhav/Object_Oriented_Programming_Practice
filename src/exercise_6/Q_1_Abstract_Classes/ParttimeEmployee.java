package exercise_6.Q_1_Abstract_Classes;

public class ParttimeEmployee extends Employee{
    double HourlyRate;
    int  numberofHours;
    public ParttimeEmployee(double HourlyRate, int numberofHours ){
        this.HourlyRate = HourlyRate;
        this.numberofHours = numberofHours;
    }
    public double ComputePay(){
        this.yearToDateEarnings = HourlyRate* (double)numberofHours;
        return yearToDateEarnings;
    }
}
