package exercise_7.Q_2Employee;
import java.lang.*;
import java.util.*;

public class Employee {
    private int id;
    public Employee(int id){
        this.id = id;
    }
    public Employee(Employee e1){
        this.id = e1.id;
    }
    public int get_id(){
        return this.id;
    }


    @Override
    public int hashCode(){
        return Integer.hashCode(id);
    }
    @Override
    protected void finalize() {
        System.out.println("Employee[" + id + "] is being garbage collected ");
    }
    @Override
    public boolean equals(Object obj){
        if(obj instanceof Employee){
            if(((Employee)obj).id == id ){
                return true;
            }
            else{
                return false;
            }
        }
        else{
            throw new IllegalArgumentException("the argument entered is not correct");
        }
    }
}
