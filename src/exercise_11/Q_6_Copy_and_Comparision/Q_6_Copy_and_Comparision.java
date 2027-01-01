package exercise_11.Q_6_Copy_and_Comparision;
import java.io.*;
import java.util.*;
public class Q_6_Copy_and_Comparision {
    public static void main(String[] args){
        Scanner input =  new Scanner(System.in);
        System.out.println("Add the file path to be copied");
        String main = input.nextLine();
        System.out.println("Add the file where the original is to be copied");
        String copy = input.nextLine();
        try{
            FileInputStream fis = new FileInputStream(main);
            BufferedInputStream bis = new BufferedInputStream(fis);
            FileOutputStream fos = new FileOutputStream(copy);
            BufferedOutputStream bos = new BufferedOutputStream(fos);
            int  pointer;
            long start1 = System.nanoTime();
            while((pointer = bis.read())!=-1){
                bos.write(pointer);
            }

            long end1 = System.nanoTime();
            long time = end1 - start1;
            System.out.println(" for buffered input stream the value of time is " + time/1000000L + "ms");

            int pointer2;
            long start2 = System.nanoTime();
            while((pointer2 = fis.read())!= -1){
                fos.write(pointer2);
            }

            long end2 = System.nanoTime();
            long time2 = end2 - start2;
            System.out.println("for normal input stream valuei is "+ time2/1000000L + "ms");
            bis.close();
            bos.close();
            fis.close();
            fos.close();

        }catch(IOException e){
            System.out.println("there is an input and output exception pls fix it " + e.getMessage());
        }
        input.close();
//comments on how this code could be better :
        // divide both the parts separately into two functions returning the time in ns
        // check the time properyl and buffered should be faster then unbuffered
        //do this properly and check with the AI code;
    }
}
