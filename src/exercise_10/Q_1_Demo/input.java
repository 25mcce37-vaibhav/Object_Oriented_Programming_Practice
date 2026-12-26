package exercise_10.Q_1_Demo;

import java.io.FileOutputStream;
import java.io.IOException;

public class input {
    public static void main(String[] args){
        try{
            FileOutputStream output = new FileOutputStream("filename.txt");
            output.write("Hello ".getBytes());
            output.close();
            System.out.println("Successfully worte to  this file ");
        }catch(IOException e){
            System.out.println("Error writing this file.");
        }
    }
}
