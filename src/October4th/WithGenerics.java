package October4th;
import java.util.ArrayList;
import java.util.Objects;

public class WithGenerics {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();
        list.add("Hello");
        //list.add(100);

        String s = list.get(0);
        System.out.println(s);

        ArrayList<Integer> list1 = new ArrayList<>();
        list1.add(20);
        list1.add(30);
        list1.add(40);
        int a = list1.get(1);
        System.out.println(a);

        for(Object o: list1){
            System.out.println(o);
        }
    }
}
