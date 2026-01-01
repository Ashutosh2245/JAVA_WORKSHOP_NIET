package FileHandlingSEPT27;
import java.io.*;
public class FileOutputStreamExample {
    public static void main(String[] args) {
        try{
            FileOutputStream fos = new FileOutputStream("Output.txt");
            String text = "Noida";
            fos.write(text.getBytes());
            fos.close();
            System.out.println("Data Written successfully");
        }
        catch (Exception e){
            System.out.println("Error: "+e.getMessage());
        }
    }
}
