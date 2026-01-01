package DAY4;
import DAY4.PrintHello;
public class Basic {
//    public static void main(String[] args) {
//        System.out.println("Hello");
//    }

//    public static void main(String args[]) {
//        System.out.println("Hello");
//    }
    public static void main(String ... args) {
        System.out.println("Hello World");
        PrintHello obj = new PrintHello();
        obj.print2();
    }
}
