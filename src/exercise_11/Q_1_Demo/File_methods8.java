package exercise_11.Q_1_Demo;

import java.io.*;

public class File_methods8 {
    public static  void main(String[] args){
        try(DataInputStream dis = new DataInputStream(new FileInputStream("filename.txt")); DataOutputStream dos = new DataOutputStream(new FileOutputStream("copy.txt"))){
            dos.writeInt(123);
            dos.writeBoolean(true);
            dos.writeDouble(34.22);
            dos.writeUTF("hello , data Stream");
            int intValue = dis.readInt();
            double doubleValue = dis.readDouble();
            boolean booleanValue = dis.readBoolean();
            String utfValue = dis.readUTF();
            System.out.println("Integer: " + intValue);
            System.out.println("Double: " + doubleValue);
            System.out.println("Boolean: " + booleanValue);
            System.out.println("String: " + utfValue);
        }catch(IOException e ){
            System.out.println("the Input and Output have a problem");
            e.printStackTrace();
        }
    }

}
