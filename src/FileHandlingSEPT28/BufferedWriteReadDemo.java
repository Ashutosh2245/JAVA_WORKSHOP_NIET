package FileHandlingSEPT28;
import java.io.*;
public class BufferedWriteReadDemo {
    public static void main(String[] args) throws IOException {
        String msg = "Hello brother";
        BufferedWriter writer = new BufferedWriter(new FileWriter("output4.txt"));
        writer.write(msg);
        writer.newLine();
        writer.close();
        System.out.println("File written successfully!");

        BufferedReader reader = new BufferedReader(new FileReader("output4.txt"));
        System.out.println("File content:");
        String line;
        while ((line = reader.readLine()) != null) {
            System.out.println(line);
        }
        reader.close();
    }
}
