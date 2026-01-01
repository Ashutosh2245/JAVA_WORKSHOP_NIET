package DAY9;
import java.util.Scanner;
public class CopiedString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String str = sc.nextLine();
        int n = str.length();
        if (n < 2) {
            System.out.println(str);
        } else {
            String str1 = str.substring(0, 2);
            for (int i = 0; i < n; i++) {
                System.out.print(str1);
            }
        }
    }
}
