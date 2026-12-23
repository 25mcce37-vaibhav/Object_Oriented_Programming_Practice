package exercise_7.Q_1.demo;

interface FirstInterface{
    public void Mymethod();
}

interface SecondInterface{
    public void MyOtherMethod();
}
class Democlass implements FirstInterface , SecondInterface{
    public void Mymethod(){
        System.out.println("my method is the best");
    }
    public void MyOtherMethod(){
        System.out.println("My other method is the best");
    }
}
public class U3_L5 {
    public static void main(String[] args){
        Democlass dc = new Democlass();
        dc.Mymethod();
        dc.MyOtherMethod();

    }
}
