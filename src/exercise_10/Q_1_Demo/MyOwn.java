package exercise_10.Q_1_Demo;

class MyOwnException extends Exception {
    String description;
    public MyOwnException(String d){
        this.description = d;
    }
    public String toString(){
        return "exercise_10.Q_1_Demo.MyOwn  " + description;
    }
}
public class MyOwn {
    public static void main(String[]  args){
        String object = null;
        try{
            if(object ==  null){
                throw new MyOwnException("String is set to null");
            }
        } catch (MyOwnException e) {
            e.printStackTrace();
        }
    }
}
