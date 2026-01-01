package October4th;
import java.util.List;
import java.util.ArrayList;

public class WildCardExample {

    // Wildcard method that can print any type of list
    public static void printList(List<?> list) {
        for (Object obj : list) {
            System.out.print(obj + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        List<Integer> intList = new ArrayList<>();
        intList.add(1);
        intList.add(2);
        intList.add(3);

        List<String> strList = new ArrayList<>();
        strList.add("A");
        strList.add("B");
        strList.add("C");

        System.out.println("Integer List:");
        printList(intList);

        System.out.println("String List:");
        printList(strList);
    }
}
