package DAY7;
import java.io.*;
public class BuffReader {
    public static void main(String[] args) throws IOException {
        BufferedReader b = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(b.readLine());
        int m = Integer.parseInt(b.readLine());
        int sum = n + m;
        System.out.println("Sum: " + sum);
    }
}
// try catch finally throw throws


// METHOD 2
//package DAY7;
//import java.io.*;
//public class BuffReader {
//    public static void main(String[] args) {
//        try {
//            BufferedReader b = new BufferedReader(new InputStreamReader(System.in));
//            int n = Integer.parseInt(b.readLine());
//            int m = Integer.parseInt(b.readLine());
//            int sum = n + m;
//            System.out.println("Sum: " + sum);
//        } catch (IOException e) {
//            System.out.println("Input error: " + e.getMessage());
//        }
//    }
//}
