package FileHandlingSEPT27;
import java.io.*;
public class NestedDirectories {
    public static void main(String[] args) {
        File nestedDir = new File("parentDir/childDir/grandChildDir");
        if(!nestedDir.exists()){
            if(nestedDir.mkdirs()){
                System.out.println("Nested directories created: "+nestedDir);
            }
            else System.out.println("Failed to create nested directories.");
        }
        else {
            System.out.println("Directories already exists.");
        }
    }
}
