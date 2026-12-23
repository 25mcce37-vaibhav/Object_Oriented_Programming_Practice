package exercise_6.Q_1_Abstract_Classes;

public class Test {
    public static void main(String[] args){
        Employee e1 = new FullTimeEmployee(1000,12);
        Employee e2 = new ParttimeEmployee(10, 160);
        System.out.println("the employee e1 will have pay  e1 "+ e1.ComputePay());
        System.out.println("the employee e2 will have pay e2 " + e2.ComputePay());
    }
}
