package exercise_11.Q_1_Demo;
import java.io.*;
public class FIle_methods {
    public static void main(String[] args){
        java.io.File myObj = new File("filename.txt");
        System.out.println(myObj.getAbsolutePath());
        System.out.println(myObj.canRead());
        System.out.println(myObj.canWrite());
        System.out.println(myObj.canExecute());
    }
}
