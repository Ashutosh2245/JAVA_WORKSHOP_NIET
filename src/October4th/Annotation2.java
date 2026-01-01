package October4th;
import java.util.*;
@SuppressWarnings("unchecked")
class Annotation2 {
    public static void main(String[] args) {
        List list = new ArrayList();
        list.add("Hello");
        list.add("World");

        List<String> strList = list;
        for(String s : strList) {
            System.out.println(s);
        }
    }
}
