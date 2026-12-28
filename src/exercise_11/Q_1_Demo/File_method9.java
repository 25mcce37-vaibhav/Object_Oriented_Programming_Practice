package exercise_11.Q_1_Demo;

import java.io.*;

public class File_method9 {
    public static void main(String[] args){
        try(RandomAccessFile raf= new RandomAccessFile("example.dat")){}catch(IOException e){
            e.printStackTrace();
        }
    }
}
