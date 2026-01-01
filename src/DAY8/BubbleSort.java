package DAY8;
import java.util.Scanner;
import MyPackage.BubbleSortAlgo;
public class BubbleSort {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.print("Enter array elements: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        BubbleSortAlgo s = new BubbleSortAlgo();
        s.sort(arr);
        System.out.print("Sorted array: ");
        s.printArray(arr);
    }
}

