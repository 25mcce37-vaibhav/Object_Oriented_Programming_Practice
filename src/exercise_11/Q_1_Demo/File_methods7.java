package exercise_11.Q_1_Demo;

import java.io.*;

public class File_methods7 {
    public static  void main(String[] args){
        try(BufferedReader br = new BufferedReader(new FileReader("filename.txt")); BufferedWriter bw =  new BufferedWriter(new FileWriter("copy.txt"))){
            String line;
            while((line = br.readLine())!= null){
                System.out.println(line);
                bw.write(line);
                bw.newLine();
            }
        }catch(IOException e){
            System.out.println("the writer and reader didnt work properly");
            e.printStackTrace();
        }
    }
}
