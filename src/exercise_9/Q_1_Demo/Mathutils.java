package exercise_9.Q_1_Demo;

public class Mathutils {
    public static int square(int x){
        return x*x;
    }
}

class  Calculator{
    public static void printSquare(int number){
        int result = Mathutils.square(number);
        System.out.println(result);
    }
}

//<<call>> Operation dependancy
