package exercise_11.Q_1_Demo;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class copy_file {
    public static void main(String[] args){
        try(FileOutputStream output = new FileOutputStream("src/exercise_11/Q_1_Demo/copy.png"); FileInputStream input = new FileInputStream("src/exercise_11/Q_1_Demo/fee_payment_details.png")){
            int b;
            while((b = input.read())!= -1){
                output.write(b);
            }
            System.out.println("File copied successfully .");
        }catch(IOException e){
            System.out.println("Error handling file");
            e.printStackTrace();
        }
    }
}
