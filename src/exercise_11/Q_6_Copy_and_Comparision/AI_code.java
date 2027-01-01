package exercise_11.Q_6_Copy_and_Comparision;

import java.io.*;
import java.util.*;
public class AI_code {
    public static long unbufferedCopy(String source, String destination)
            throws IOException {
        long start = System.nanoTime();
        FileInputStream fis = new FileInputStream(source);
        FileOutputStream fos = new FileOutputStream(destination);
        int data;
        while ((data = fis.read()) != -1) {
            fos.write(data);
        }
        fis.close();
        fos.close();
        long end = System.nanoTime();
        return end - start;
    }
    public static long bufferedCopy(String source, String destination)
            throws IOException {
        long start = System.nanoTime();
        BufferedInputStream bis = new BufferedInputStream(
                new FileInputStream(source)
        );
        BufferedOutputStream bos = new BufferedOutputStream(
                new FileOutputStream(destination)
        );
        int data;

        while ((data = bis.read()) != -1) {

            bos.write(data);
        }
        bis.close();
        bos.close();
        long end = System.nanoTime();
        return end - start;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter source file path: ");
        String source = sc.nextLine();
        File inputFile = new File(source);
        if (!inputFile.isFile() || !inputFile.canRead()) {
            System.out.println("Source file does not exist or is unreadable.");
            sc.close();
            return;
        }
        System.out.print("Enter unbuffered destination path: ");
        String unbufferedDestination = sc.nextLine();
        System.out.print("Enter buffered destination path: ");
        String bufferedDestination = sc.nextLine();
        try {
            File output1 = new File(unbufferedDestination);
            File output2 = new File(bufferedDestination);
            if (inputFile.getCanonicalPath().equals(
                    output1.getCanonicalPath()) ||
                    inputFile.getCanonicalPath().equals(
                            output2.getCanonicalPath()) ||
                    output1.getCanonicalPath().equals(
                            output2.getCanonicalPath())) {
                System.out.println("All three file paths must be different.");
                sc.close();
                return;
            }
            long unbufferedTime = unbufferedCopy(
                    source, unbufferedDestination
            );
            long bufferedTime = bufferedCopy(
                    source, bufferedDestination
            );
            System.out.println("\nCOPY COMPLETED SUCCESSFULLY");
            System.out.println(
                    "File size: " + inputFile.length() + " bytes"
            );
            System.out.println(
                    "Unbuffered time: " +
                            unbufferedTime / 1_000_000.0 + " ms"
            );
            System.out.println(
                    "Buffered time: " +
                            bufferedTime / 1_000_000.0 + " ms"
            );
            if (bufferedTime < unbufferedTime) {
                System.out.println("Buffered copying was faster.");

            }
            else {
                System.out.println(
                        "Unbuffered copying was faster in this run."
                );
            }
        }
        catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        }
        sc.close();
    }
}
