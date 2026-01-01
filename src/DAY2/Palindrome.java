package DAY2;
import java.util.*;
public class Palindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int num = sc.nextInt();
        int rev = 0;
        int n = num;
        while (n>0) {
            int digit = n % 10;
            rev = rev * 10 + digit;
            n /= 10;
        }
        if(num == rev) System.out.println("Palindrome");
        else System.out.println("Not Palindrome");
    }
}
