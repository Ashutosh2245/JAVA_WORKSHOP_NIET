package DAY8;
import java.util.*;
import java.io.*;
public class CharToStr {
    public static void main(String[] args) throws IOException{
        char[] ch = {'A','S','H','U'};
        String s = new String(ch);
        System.out.println(s);
        String s1 = "Ashutosh";
        System.out.println(s1);
        String s2 = new String("Ashutosh");
        System.out.println(s2);
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter String(Scanner): ");
        String s3 = sc.nextLine();
        System.out.println(s3);
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String s4 = br.readLine();
        System.out.println(s4);
        System.out.println(s4.toLowerCase());
        System.out.println(s4.toUpperCase());
    }
}
