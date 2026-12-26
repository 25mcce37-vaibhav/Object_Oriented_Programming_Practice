package exercise_10.Q_1_Demo;
import java.util.*;
import java.lang.*;
public class interator {
    public static void main(String[] args){
        ArrayList<String> cars = new ArrayList<String>();
        cars.add("Volvo");
        cars.add("BMW");
        cars.add("toyota");
        cars.add("mazda");

        //Get an iterator for the ArrayList
        Iterator<String> it = cars.iterator();
        while(it.hasNext()){
            System.out.println(it.next());
        }
        //try all three of them get and add for list and Set and for map you can use put
        //list - set , remove , clear   ,add , change , remove
        //linkedlist - addFirst , addLast, removeFirst , removeLast , getFirst , getLast
        //set - add , remove , contains , size, clear
        // map -  put , gets , remove, containsKey , keySet
    }
}
