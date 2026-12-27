package exercise_11.Q_1_Demo;

import java.io.*;
import java.util.*;
public class File_methods3 {
    public static void main(String[] args){
        File myObj =  new File("filename1.txt");
        try(Scanner reader =  new Scanner(myObj)){
            while(reader.hasNextLine()){
                String data = reader.nextLine();
                System.out.println(data);
            }
            if(myObj.exists()){
                System.out.println("File name: " + myObj.getName());
                System.out.println("File path: " + myObj.getAbsolutePath());
                System.out.println("Writable: " + myObj.canWrite());
                System.out.println("Readable: " + myObj.canRead());
                System.out.println("Executable: " + myObj.canExecute());
                System.out.println("file size in bytes "+ myObj.length());
            }else{
                System.out.println("the file does not exist");
            }

            if(myObj.delete()){
                System.out.println("Deleted the file : " + myObj.getName());
            }else{
                System.out.println("Failed to delete the file");
            }
        }catch(IOException e){
            System.out.println("An error occured");
            e.printStackTrace();
        }
    }

}
