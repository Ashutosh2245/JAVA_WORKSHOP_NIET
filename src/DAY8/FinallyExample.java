package DAY8;
import java.io.*;
public class FinallyExample {
    public static void main(String[] args) {
        try {
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            System.out.print("Enter a number: ");
            int num = Integer.parseInt(br.readLine());
            System.out.println("Number: " + num);
        } catch (IOException e) {
            System.out.println("Input error!");
        } catch (NumberFormatException e) {
            System.out.println("Invalid number!");
        } finally {
            System.out.println("This block always runs.");
        }
    }
}

