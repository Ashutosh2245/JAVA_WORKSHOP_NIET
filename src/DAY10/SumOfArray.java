package DAY10;
import java.util.Scanner;
class Addition implements Runnable {
    public void run() {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter array size: ");
            int n = sc.nextInt();
            int[] arr = new int[n];
            System.out.print("Enter array elements: ");
            for (int i = 0; i < n; i++){
                arr[i] = sc.nextInt();
            }
            int sum = 0;
            for (int i = 0; i < n; i++) {
                sum += arr[i];
            }
            System.out.println("Sum of array = " + sum);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
public class SumOfArray {
    public static void main(String[] args) {
        Thread t = new Thread(new Addition());
        t.start();
    }
}
