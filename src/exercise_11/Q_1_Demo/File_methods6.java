package exercise_11.Q_1_Demo;
import java.io.*;
public class File_methods6 {
    public static void main(String[] args){
        try(FileReader fr = new FileReader("filename.txt") ; FileWriter fw = new FileWriter("copy.txt"); ){
//            File cp = new File("copy.txt");
//            cp.createNewFile();
            int data;
            while((data= fr.read()) != -1){
                System.out.println((char)data);
                fw.write(data);
            }
        }catch(IOException e){
            System.out.println("there is an issue in Input/Output operations");
            e.printStackTrace();
        }

    }
}
