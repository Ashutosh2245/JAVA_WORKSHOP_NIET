package DAY10;
import java.util.Scanner;
class Sum implements Runnable {
    public void run() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.print("Enter array elements: ");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int sum = 0;
        for (int i = 0; i < n; i++) {
            sum += arr[i];
        }
        System.out.println("Sum of array = " + sum);
    }
}
public class SumArray {
    public static void main(String[] args) {
        Sum s = new Sum();
        Thread t = new Thread(s);
        t.start();
    }
}
