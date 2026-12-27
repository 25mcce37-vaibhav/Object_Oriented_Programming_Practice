package exercise_11.Q_1_Demo;
import java.util.*;
import java.io.*;
import java.math.*;
import java.lang.*;
public class iterar {
    public static void main(String[]  args){
        ArrayList<Integer> intarr = new ArrayList<>();
        intarr.add(10);
        intarr.add(2);
        intarr.add(3);
        intarr.add(40);
        Iterator<Integer> it = intarr.iterator();
        Collections.sort(intarr,Collections.reverseOrder()); //this is used  for descending as reverseOrder is the comparator and intarr is list , next lexture might be able to explain it;
        System.out.println(intarr);
        int index = Collections.binarySearch(intarr,5);
        System.out.println("the number 5 is at index: " + index);
        while(it.hasNext()){
            Integer i = it.next();
            if(i<10){
                it.remove();
            }
        }
        System.out.println(intarr);  //Collections.swap() Collections.max() Collections.min() Collections.shuffle() Collections.frequency(
    }
}
