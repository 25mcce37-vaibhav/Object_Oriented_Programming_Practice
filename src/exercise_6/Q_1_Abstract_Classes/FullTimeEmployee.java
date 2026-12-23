package exercise_6.Q_1_Abstract_Classes;

public class FullTimeEmployee extends Employee {
    int monthlyRate;
    int numberofMonths;
    public FullTimeEmployee(int mr, int nom){
        this.monthlyRate = mr;
        this.numberofMonths = nom;
    }

    public double ComputePay(){
        this.yearToDateEarnings = (double)monthlyRate * (double)numberofMonths;
        return yearToDateEarnings;
    }
}
