package exercise_10.Q_1_Demo;

import java.nio.charset.StandardCharsets;
import java.util.*;
import java.lang.*;
import java.util.regex.*;
import java.io.*;

public class output_3 {
    public static void writeToFile(String filename , String text)throws IOException{
        FileOutputStream output = new FileOutputStream(filename);
        output.write(text.getBytes());
        output.close();
        System.out.println("Successfully wrote to this file");
    }
    public static void main(String[] args){
        String filename = "filename.txt";
        String text = "Hello world";
        try{
            writeToFile(filename,text);
        }catch(IOException e){
            System.out.println("there is an error in input output Stream");
        }

    }
}
