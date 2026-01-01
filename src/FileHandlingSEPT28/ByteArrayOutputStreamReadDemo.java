package FileHandlingSEPT28;
import java.io.*;
public class ByteArrayOutputStreamReadDemo {
    public static void main(String[] args) throws IOException {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        String msg = "Hello Java!!";
        baos.write(msg.getBytes());

        FileOutputStream fos = new FileOutputStream("output1.txt");
        baos.writeTo(fos);
        fos.close();

        byte[] fileData = baos.toByteArray();
        ByteArrayInputStream bais = new ByteArrayInputStream(fileData);

        System.out.print("File content read from byte array: ");
        int ch;
        while ((ch = bais.read()) != -1) {
            System.out.print((char) ch);
        }
        baos.close();
        bais.close();
    }
}
