package FileHandlingSEPT28;
import java.io.*;
public class ByteArrayInputStreamReadDemo {
    public static void main(String[] args) throws IOException {
        byte[] data = "Hello Java Streams!!".getBytes();
        FileOutputStream fos = new FileOutputStream("output.txt");
        fos.write(data);
        fos.close();
        System.out.println("File created successfully!");

        ByteArrayInputStream bais = new ByteArrayInputStream(data);
        System.out.print("Reading from ByteArrayInputStream: ");
        int ch;
        while ((ch = bais.read()) != -1) {
            System.out.print((char) ch);
        }
        bais.close();
    }
}
