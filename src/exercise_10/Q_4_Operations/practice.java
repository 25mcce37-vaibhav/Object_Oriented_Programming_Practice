package exercise_10.Q_4_Operations;
import java.util.*;
import java.lang.*;
import java.util.regex.*;
import java.io.*;

class Set_Operations<T>{
    public <T> Set<T> union(Set<T> a, Set<T> b){
        Set<T> result = new LinkedHashSet<>();
        result.addAll(a);
        result.addAll(b);
        return result;
    }
    public <T> Set<T> Intersection(Set<T>  a, Set<T> b){
        Set<T> result = new LinkedHashSet<>();
        for(T item : a){
            if(b.contains(item)){
                result.add(item);
            }
        }
        return result;
    }
    public <T> Set<T> Difference(Set<T> a, Set<T> b) {
        Set<T> result = new LinkedHashSet<>();
        for(T item: a){
            if(!b.contains(item)){
                result.add(item);
            }
        }
        return result;
    }

}
public class practice {
    public static void main(String[] args){
        Set_Operations<Integer> intoperations = new Set_Operations<>();
        Set_Operations<String> Stringoperations = new Set_Operations<>();
        Set<Integer> intset1 = new LinkedHashSet<>();
        intset1.add(10);
        intset1.add(20);
        intset1.add(30);
        intset1.add(40);
        intset1.add(50);
        Set<Integer> intset2 = new LinkedHashSet<>();
        intset2.add(10);
        intset2.add(11);
        intset2.add(30);
        intset2.add(11);
        intset2.add(50);
        System.out.println(intset1);
        System.out.println(intset2);
        System.out.println("Union = " + intoperations.union(intset1, intset2));
        System.out.println("Intersection = " + intoperations.Intersection(intset1, intset2));
        System.out.println("Difference = " + intoperations.Difference(intset1, intset2));

    }
}
