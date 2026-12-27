package exercise_11.Q_1_Demo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class Car implements Comparable{
    public String model;
    public String brand;
    public int year;
    public Car(String b, String m , int y){
        brand = b;
        model = m;
        year = y;
    }
    @Override
    public int compareTo(Object obj){
        Car b = (Car)obj;
        if(year>b.year)return 1;
        else if(year < b.year)return -1;
        return 0;
    }
}
class SortByYear implements Comparator {
    @Override
    public int compare(Object obj1 , Object obj2){
        Car a = (Car)obj1;
        Car b = (Car)obj2;
        if(a.year<b.year){
            return -1;
        }
        else if(a.year > b.year){
            return 1;
        }
        else{
            return 0;
        }
    }
}
public class Advanced_Sorting {
    public static void main(String[] args){
        Car a = new Car("BMW", "X5" , 1985);
        Car  b = new Car("Toyota", "helix",1919 );
        Car c = new Car("maruti","Dzire", 2001);
        List<Car> CarsList = new ArrayList<Car>();
        CarsList.add(a);
        CarsList.add(b);
        CarsList.add(c);
        SortByYear sby = new SortByYear();
        for(Car item : CarsList){
            System.out.println(item.brand + "  " + item.model + "  " + item.year);
        }
        Collections.sort(CarsList);
        for(Car item : CarsList){
            System.out.println(item.brand + "  " + item.model + "  " + item.year);
        }
    }
}
