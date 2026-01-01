package FileHandlingSEPT28;
import java.io.*;
public class ByteArrayOutputToFile {
    public static void main(String[] args) throws IOException {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        String msg = "Hello Java!!";
        baos.write(msg.getBytes());
        FileOutputStream fos = new FileOutputStream("output1.txt");
        baos.writeTo(fos);
        baos.close();
        fos.close();
        System.out.println("File created successfully!");
    }
}
