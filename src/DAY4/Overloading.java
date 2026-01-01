package DAY4;
public class Overloading {
    public void add(int a, int b){
        int c= a+b;
        System.out.println("Addition: "+c);
    }
    public  void add(int a, int b ,int c){
        int d= a+b+c;
        System.out.println("Addition: "+d);
    }
    public void add(float a, float b){
        float e = a+b;
        System.out.println("Addition: "+e);
    }

    public static void main(String[] args) {
        Overloading obj = new Overloading();
        obj.add(2,3);
        obj.add(2,3,5);
        obj.add(2.55f,7.544f);
    }
}
// Method Overloading