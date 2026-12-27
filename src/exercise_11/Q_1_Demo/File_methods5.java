package exercise_11.Q_1_Demo;

import java.io.FileOutputStream;
import java.io.IOException;

public class File_methods5 {
    public static void main(String[] args){
        String text = " Hello  world";
        try(FileOutputStream output = new FileOutputStream("filename.txt")){
            output.write(text.getBytes());
            System.out.println("successfully wrote to the file");
        }catch(IOException e){
            System.out.println(" the output file Stream didnt work properly");
            e.printStackTrace();
        }
    }
}

