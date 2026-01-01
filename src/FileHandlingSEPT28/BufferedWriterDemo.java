package FileHandlingSEPT28;
import java.io.*;
public class BufferedWriterDemo {
    public static void main(String[] args) throws IOException {
        BufferedWriter writer = new BufferedWriter(new FileWriter("output5.txt"));
        writer.write("Hello Java");
        writer.newLine();
        writer.write("I am Ashutosh.");
        writer.newLine();
        writer.close();
        System.out.println("File written successfully!");
        BufferedReader reader = new BufferedReader(new FileReader("output5.txt"));
        String line;
        System.out.println("File content:");
        while ((line = reader.readLine()) != null) {
            System.out.println(line);
        }
        reader.close();
    }
}
