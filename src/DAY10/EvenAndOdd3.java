package DAY10;
import java.util.Scanner;
class EvenTh extends Thread {
    public void run() {
        for (int i = 0; i <= EvenAndOdd3.n; i += 2) {
            System.out.println("Even: " + i);
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
class OddTh extends Thread {
    public void run() {
        for (int i = 1; i <= EvenAndOdd3.n; i += 2) {
            System.out.println("Odd: " + i);
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
public class EvenAndOdd3 {
    public static int n;
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        n = sc.nextInt();
        EvenTh t1 = new EvenTh();
        OddTh t2 = new OddTh();
        t1.start();
        t2.start();
    }
}
