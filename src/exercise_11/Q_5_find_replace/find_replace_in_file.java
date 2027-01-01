package exercise_11.Q_5_find_replace;
import java.io.*;
import java.util.*;

public class find_replace_in_file {
    public static void main(String[] args){
        Scanner input  = new Scanner(System.in);
        System.out.println("Enter the filepath");
        String path = input.nextLine();
        System.out.println("Enter the word to be replaced ");
        String old = input.nextLine();
        System.out.println("Enter the word to be given ");
        String new_word = input.nextLine();
        try{
            FileReader fr =  new FileReader(path);
            BufferedReader br = new BufferedReader(fr);
            StringBuilder content = new StringBuilder();
            String line;
            while((line = br.readLine())!=null){
                content.append(line);
                content.append(System.lineSeparator());
            }
            br.close();
            String updatedContent = content.toString().replace(old,new_word);

            FileWriter fw = new FileWriter(path, false);
            BufferedWriter bw = new BufferedWriter(fw);
            bw.write(updatedContent);
            bw.close();
            System.out.println("replacement completed successfully !");
            System.out.println("updated file content : ");
            System.out.println(updatedContent);

        }catch(IOException e){
            System.out.println("the exception is related to input and output and need to be fixed");
            e.printStackTrace();
        }
        input.close();
    }
}
