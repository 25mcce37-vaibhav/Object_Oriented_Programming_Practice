package exercise_11.Q_1_Demo;

import java.util.*;
import java.io.IOException;
import java.io.*;

public class File_methods2 {
    public static void main(String[] args){
        try{
            File myObj = new File("filename1.txt");
            if(myObj.createNewFile()){
                System.out.println("File created " + myObj.getName() + " and this is its path " + myObj.getAbsolutePath());
            }
            else{
                System.out.println("File already exists. ");
            }
        }catch(IOException e){
            System.out.println("An error occured.");
            e.printStackTrace();
        }
    }
}
