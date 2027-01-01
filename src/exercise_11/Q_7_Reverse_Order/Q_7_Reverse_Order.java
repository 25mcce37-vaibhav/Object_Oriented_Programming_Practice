package exercise_11.Q_7_Reverse_Order;
import java.util.*;
import java.io.*;
public class Q_7_Reverse_Order {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("enter the path of the file which should be printed in reverse order ");
        String path = input.nextLine();
        try{}catch(IOException e){
            System.out.println("there ia an exception in the input and output file "+e.getMessage());
        }
        input.close();
    }
}
