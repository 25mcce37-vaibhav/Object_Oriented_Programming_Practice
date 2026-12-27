package exercise_10.Q_4_Operations;


import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Set;

class SetOperations<T>{
    public Set<T> union(Set<T> a, Set<T> b){
        Set<T> result = new LinkedHashSet<>();
        result.addAll(a);
        result.addAll(b);
        return result;
    }
    public Set<T> intersection(Set<T> a, Set<T> b){
        Set<T> result = new LinkedHashSet<>();
        for(T item : a){
            if(b.contains(item)){
                result.add(item);
            }
        }
        return result;
    }
    public Set<T> difference(Set<T> a , Set<T> b){
        Set<T> result =  new LinkedHashSet<>();
        for(T item: a){
            if(!b.contains(item)){
                result.add(item);
            }
        }
        return result;
    }
}
public class Q_4_Set_Operations {
    public static void main(String[] args){
        SetOperations<Integer> intOperations =  new SetOperations<>();
        SetOperations<String> stringOperations =  new SetOperations<>();
        //INTEGER SETS

        Set<Integer> A = new LinkedHashSet<>(
                Arrays.asList(10,20,30,40)
        );
        Set<Integer> B = new LinkedHashSet<>(
                Arrays.asList(30,40,50,60)
        );

        System.out.println("Integer set operations");
        System.out.println("Set A: " + A);
        System.out.println("Set B: " + B);

        System.out.println("Union: " + intOperations.union(A,B));
        System.out.println("Intersection: " + intOperations.intersection(A,B));
        System.out.println("Difference(A-B): " + intOperations.difference(A,B));

        //String sets
        Set<String> X = new LinkedHashSet<>(
                Arrays.asList("Java","Python","C","C++")
        );

        Set<String> Y = new LinkedHashSet<>(
                Arrays.asList("Python", "JavaScript", "C++")
        );

        System.out.println("\nSTRING SET OPERATIONS");
        System.out.println("Set X: " + X);
        System.out.println("Set Y: " + Y);

        System.out.println("Union:  " + stringOperations.union(X,Y));
        System.out.println("Intersection:  " + stringOperations.intersection(X,Y));
        System.out.println("Difference(X-Y):  " + stringOperations.difference(X,Y));
    }
}
