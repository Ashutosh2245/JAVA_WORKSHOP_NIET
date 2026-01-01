package DAY9;
import java.util.Scanner;
public class UsernamePassword {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String storedUsername = "Ashutosh";
        String storedPassword = "2005@#";
        System.out.print("Enter username: ");
        String User = sc.nextLine();
        System.out.print("Enter password: ");
        String Pass = sc.nextLine();
        if (storedUsername.equals(User) && storedPassword.equals(Pass)) {
            System.out.println("Welcome, " + User + "!");
        } else {
            System.out.println("Invalid username or password.");
        }
    }
}
