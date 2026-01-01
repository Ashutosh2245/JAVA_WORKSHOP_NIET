package DAY4;
public class PrintHello {
    public static void main(String[] args) {
        String s = "Ashutosh";
        print();
        System.out.println(PrintHello.print1(s));
        PrintHello obj = new PrintHello();
        obj.print2();
    }
    static void print(){
        System.out.println("Hello");
    }
    static String print1(String s){
        return s;
    }
    void print2(){
        System.out.println("Good Morning!");
    }
}
