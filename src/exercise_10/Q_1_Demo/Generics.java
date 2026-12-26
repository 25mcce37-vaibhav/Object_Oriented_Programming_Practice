package exercise_10.Q_1_Demo;

import java.util.ArrayList;
import java.util.HashMap;

class Box<T>{
    private T value;
    public Box(T value){
        this.value =  value;
    }
    public void set(T value){
        this.value = value;
    }
    public T get(){
        return this.value;
    }
}
class Stats<T extends Number>{
    T[] nums;
    Stats(T[] nums){
        this.nums = nums;
    }

    double average(){
        double sum =0;
        for(T num: nums){
            sum += num.doubleValue();
        }
        return sum/nums.length;
    }
}
public class Generics {

    public static <T> void printArray(T[]  array){
        for (T item : array){
            System.out.println(item);
        }
    }
    public static void main(String[] args){
        ArrayList cars = new ArrayList();
        cars.add("volvo");
        System.out.println(cars.get(0));
        Box<String> stringBox = new Box<>("hello");
        System.out.println(stringBox.get());
        stringBox.set("my name is vaibhav");
        System.out.println(stringBox.get());

        Box<Integer> intbox = new Box<>(100);
        System.out.println(intbox.get());
        intbox.set(123);
        System.out.println(intbox.get());

        String[]  names = {"vaibhav", "rajat", "saket", "harsh"};
        Integer[] num = {12,43,11,76,44,99};
        printArray(names);
        printArray(num);
        Integer[] intarr = {12,44,22,44};
        Stats<Integer> st = new Stats<>(intarr);
        Long[] longarr = {53L,12L,88L,543L,76L};
        Stats <Long> ln = new Stats<>(longarr);
        System.out.println("the average of all the members of the array intarr is " + st.average() + " and longarr is "+ ln.average());
        HashMap<String,String> capital_cities =  new HashMap<>();
        capital_cities.put("India","New Delhi");
        capital_cities.put("pakistan","islamabad");
        capital_cities.put("Australia","canberra");
        capital_cities.put("afghanistan","kabul");
        System.out.println(capital_cities.get("India"));
        System.out.println(capital_cities.get("pakistan"));
        System.out.println(capital_cities.get("Australia"));
        System.out.println(capital_cities.get("afghanistan"));
        for(String i : capital_cities.keySet()){
            System.out.println("the value described at the key "+ i + " is " + capital_cities.get(i));
        }
    }
}
