package FileHandlingSEPT27;
import java.io.*;
public class CopyFileExample {
    public static void main(String[] args) {
        try{
            FileInputStream fis = new FileInputStream("input.txt");
            FileOutputStream fos  = new FileOutputStream("copy.txt");
            int i;
            while((i=fis.read()) != -1){
                fos.write(i);
            }
            fis.close();
            fos.close();
            System.out.println("File copied successfully.");
        }
        catch (IOException e){
            System.out.println("Error: "+e.getMessage());
        }
    }
}
