package DAY7;
import java.util.Scanner;
public class WeekDays {
    public static void main(String[] args) {
        String[] days = { "Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"};
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter day number: ");
        int day = sc.nextInt();
        switch (day) {
            case 1:
                System.out.println("Day is: " + days[0]);
                break;
            case 2:
                System.out.println("Day is: " + days[1]);
                break;
            case 3:
                System.out.println("Day is: " + days[2]);
                break;
            case 4:
                System.out.println("Day is: " + days[3]);
                break;
            case 5:
                System.out.println("Day is: " + days[4]);
                break;
            case 6:
                System.out.println("Day is: " + days[5]);
                break;
            case 7:
                System.out.println("Day is: " + days[6]);
                break;
            default:
                System.out.println("Invalid day number!");
        }
    }
}
