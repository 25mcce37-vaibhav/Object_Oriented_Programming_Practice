package exercise_11.Q_4_CountingData;
import java.nio.Buffer;
import java.util.*;
import java.io.*;
public class Q_4_countingstuff {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("enter the file path: ");
        String path = input.nextLine();
        int lines =0;
        int words = 0;
        int characters =0;
        int spaces =0;

        try{
            FileReader fr = new FileReader(path);
            BufferedReader br = new BufferedReader(fr);
            String line;
            while((line = br.readLine()) != null){
                lines++;

                characters += line.length();
                for(int i =0;i<line.length();i++){
                    if(line.charAt(i) == ' '){
                        spaces ++;
                    }
                }
                String trimmed = line.trim();
                if(!trimmed.isEmpty()){
                    String[] wordArray = trimmed.split("\\s+");
                    words += wordArray.length;
                }
            }
            br.close();

            //Displaying the results
            System.out.println("\n FILE STATISTICS ");
            System.out.println("Total Lines: " + lines);
            System.out.println("Total Words: " + words);
            System.out.println("Total Characters: " + characters);
            System.out.println("Total Spaces: " + spaces);
        }catch(IOException e){
            System.out.println("there is a problem in input and output here in this " + e.getMessage());
            e.printStackTrace();
        }
        input.close();
    }
}
