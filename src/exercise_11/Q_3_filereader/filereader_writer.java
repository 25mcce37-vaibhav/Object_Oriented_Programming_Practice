package exercise_11.Q_3_filereader;
import java.io.*;
import java.util.*;
import java.lang.*;

public class filereader_writer {
    public static void main(String[] args){
        try{
            BufferedReader br = new BufferedReader(new FileReader("notes.txt"));
            BufferedWriter bw = new BufferedWriter(new FileWriter("notes.txt"));
            Scanner input = new Scanner(System.in);
            for(int i =0 ;i<5;i++){
                System.out.println("Enter the line to be entered in the notes.txt file");
                String stuff = input.nextLine();
                bw.write(stuff);
                bw.newLine();
            }
            bw.close();
            System.out.println("data is saved successfully");
            input.close();
            String sr;
            System.out.println("content of notes.txt");
            while((sr = br.readLine()) != null){
                System.out.println(sr);
            }
            br.close();
        }catch(IOException e){
            e.printStackTrace();
        }
    }
}
