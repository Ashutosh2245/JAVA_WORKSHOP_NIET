package DAY10;
import java.util.Scanner;
class Num implements Runnable {
    public void run() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int n = sc.nextInt();
        for (int i = 0; i <= n; i++) {
            if (i % 2 == 0) {
                System.out.println("Even: " + i);
                try {
                    Thread.sleep(100);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            else{
                System.out.println("Odd: "+i);
                try {
                    Thread.sleep(100);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }
}
public class EvenAndOdd {
    public static void main(String[] args) {
        Num obj = new Num();
        Thread t = new Thread(obj);
        t.start();
    }
}
