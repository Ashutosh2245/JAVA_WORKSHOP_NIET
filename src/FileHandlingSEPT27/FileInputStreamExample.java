package FileHandlingSEPT27;
import java.io.*;
public class FileInputStreamExample {
    public static void main(String[] args) {
        try{
            FileInputStream fis = new FileInputStream("FileInputStreamExample.java");
            int i;
            while ((i=fis.read()) != 1){
                System.out.println((char)i);
            }
            fis.close();
        }
        catch (Exception e){
            System.out.println("Error: "+e.getMessage());
        }
    }
}
