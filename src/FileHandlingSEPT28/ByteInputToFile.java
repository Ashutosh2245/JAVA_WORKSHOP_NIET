package FileHandlingSEPT28;
import java.io.*;
public class ByteInputToFile {
    public static void main(String[] args) throws IOException {
        byte[] data = "Hello Ashutosh".getBytes();
        ByteArrayInputStream bais = new ByteArrayInputStream(data);
        FileOutputStream fos = new FileOutputStream("output.txt");
        int ch;
        while ((ch = bais.read()) != -1) {
            fos.write(ch);
        }
        bais.close();
        fos.close();
        System.out.println("File created successfully!");
    }
}
