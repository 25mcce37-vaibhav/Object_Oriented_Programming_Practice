package exercise_11.Q_1_Demo;

import java.io.*;

public class File_method9 {
    public static void main(String[] args){
        try(RandomAccessFile raf= new RandomAccessFile("example_data.dat","rw")){
            raf.writeInt(123);  // 4 bytes
            raf.writeDouble(22.11); // 8 bytes
            raf.writeUTF("Hello Java"); // writes dynamic bytes (String metadata = data)
            System.out.println("Current file pointer position " + raf.getFilePointer());
            System.out.println("total file length: " + raf.length() + " bytes");
            raf.seek(4);
            raf.seek(raf.length());
            raf.writeBoolean(true);
            raf.seek(0);
            raf.writeInt(999);
            raf.seek(0);
            System.out.println("the new integer at byte 0. "+ raf.readInt());

        }catch(IOException e){
            e.printStackTrace();
        }
    }
}
