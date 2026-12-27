package exercise_11.Q_1_Demo;

import java.io.*;

public class File_methods4 {
    public static void main(String[] args){
        try(FileInputStream input = new FileInputStream("filename.txt")){
            int i ;
            while((i= input.read()) != -1){
                System.out.print((char)i);
            }
        }catch(IOException e){
            System.out.println("the input reader didnt work properly");
            e.printStackTrace();
        }
    }
}
