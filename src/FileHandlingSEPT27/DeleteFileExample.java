package FileHandlingSEPT27;
import java.io.*;
public class DeleteFileExample {
    public static void main(String[] args) {
        File f = new File("ABC.txt");
        if(f.delete()) {
            System.out.println("Deleted the file: "+f.getName());
        }
        else System.out.println("Failed to delete the file.");
    }
}
