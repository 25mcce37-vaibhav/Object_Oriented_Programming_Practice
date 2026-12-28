package exercise_11.Q_2_filepath;
import java.util.*;
import java.lang.*;
import java.io.*;
public class Q_2_file {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println(" give the file path to be checked and details displayed");
        String filepath = input.nextLine();
        try{
            File fp = new  File(filepath);
            System.out.println("filename: " + fp.getName());
            System.out.println("exists: " + fp.exists());
            if(fp.isDirectory()){
                System.out.println("it is a directory");
                System.out.println("");
            }else if(fp.isFile()){
                System.out.print("it is a file ");
            }
            System.out.print("readable , writable , and executable: -");
            if(fp.canRead()){
                System.out.print("r");
            }
            if(fp.canWrite()){
                System.out.print("w");
            }
            if(fp.canExecute()){
                System.out.print("e");
            }
            System.out.println(" ");
            System.out.println("Size in bytes: " + fp.length() + " bytes");
        }catch(Exception e){
            e.printStackTrace();
        }

        input.close();
    }
}
