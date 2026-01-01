package DAY5;
class A{
    String city = "Delhi";
}
class B extends A{
    String city = "Greater Noida";
    public void show(){
        System.out.println("City: "+super.city);
        System.out.println("City: "+city);
    }
}
public class Super2 {
    public static void main(String[] args) {
        B obj = new B();
        obj.show();
    }
}
