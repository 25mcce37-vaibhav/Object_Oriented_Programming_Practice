
package exercise_11.Q_1_Demo;

import java.io.*;

public class File_methods8 {

    public static void main(String[] args) {
        try(DataOutputStream dos = new DataOutputStream(new FileOutputStream("example.dat")); DataInputStream dis = new DataInputStream(new FileInputStream("example.dat"))){
            dos.writeInt(123);
            dos.writeDouble(11.22);
            dos.writeBoolean(true);
            dos.writeUTF("hi , data output stream");
            int intValue = dis.readInt();
            double doubleValue = dis.readDouble();
            boolean booleanValue = dis.readBoolean();
            String utfValue = dis.readUTF();
            System.out.println("Integer: " + intValue);
            System.out.println("Double: " + doubleValue);
            System.out.println("boolean: " + booleanValue);
            System.out.println("String: " + utfValue);
        }catch(IOException e){
            e.printStackTrace();
        }
    }
}

