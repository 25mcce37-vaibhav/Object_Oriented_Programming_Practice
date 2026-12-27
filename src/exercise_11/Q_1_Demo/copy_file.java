package exercise_11.Q_1_Demo;

import java.io.FileOutputStream;
import java.io.IOException;

public class copy_file {
    public static void main(String[] args){
        try(FileOutputStream output = new FileOutputStream()){

        }catch(IOException e){
            System.out.println("the input output stream is having a problem");
            e.printStackTrace();
        }
    }
}
