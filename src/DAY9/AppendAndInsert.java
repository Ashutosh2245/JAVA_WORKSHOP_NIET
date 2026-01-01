package DAY9;
public class AppendAndInsert {
    public static void main(String[] args) {
        StringBuffer sb = new StringBuffer("Hello");
        System.out.println(sb);
        sb.append(" world");
        System.out.println(sb);
        sb.insert(4," world");
        System.out.println(sb);
        System.out.println(sb.delete(0,4));
    }
}
