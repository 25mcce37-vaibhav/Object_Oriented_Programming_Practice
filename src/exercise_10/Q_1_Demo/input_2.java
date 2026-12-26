package exercise_10.Q_1_Demo;

import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class input_2 {
    public static void main(String[] args){
        try(FileOutputStream output = new FileOutputStream("filename.txt")){
            output.write("Hello".getBytes());
            System.out.println("successfully printed in the file");
        }catch(IOException e){
            System.out.println("Error writing file");
        }
    }
}
