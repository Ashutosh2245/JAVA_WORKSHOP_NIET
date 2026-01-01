package October4th;
import java.util.ArrayList;
public class WithOutGenerics {
    public static void main(String[] args) {
        ArrayList list = new ArrayList();
        list.add("HELLO");
        list.add(100);
        String s = (String) list.get(0);
        System.out.println(s);

        int n = (int) list.get(1);
        System.out.println(n);
    }
}
