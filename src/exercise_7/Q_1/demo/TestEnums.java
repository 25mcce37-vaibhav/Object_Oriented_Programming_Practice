package exercise_7.Q_1.demo;

public class TestEnums {
    public static void main(String[] args){
        first myvar = first.MEDIUM;
        System.out.println(myvar.getDescription());
        System.out.println(myvar);

        for(first mrvar1: first.values()){
            System.out.println(mrvar1 + " " + mrvar1.getDescription());
        }
    }
}
