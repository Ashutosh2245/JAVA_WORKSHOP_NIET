package DAY5;
class FinalVar{
    final float PI = 3.14f;
    int a = 45;
    public void display(){
        System.out.println("PI: "+PI);
        System.out.println("a: "+a);
        a = 90;
        System.out.println("a: "+a);
        // PI = 4.5f; -->> Can not assign value to final keyword
    }
}
public class FinalVariable {
    public static void main(String[] args) {
        FinalVar obj = new FinalVar();
        obj.display();
    }
}
