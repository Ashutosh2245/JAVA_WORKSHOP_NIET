package October4th;
class Outer2 {
    static int n = 150;
    static class Inner2{
        static int m = 20;
        static void show(){
            //static int m = 20; Yaha pe declare nhi kr skte
            int p = 30;
            System.out.println("Num: "+n);
            System.out.println("Num2: "+m);
            System.out.println("Num3: "+p);
       }
    }
}
class Main3{
    public static void main(String[] args) {
        Outer2.Inner2.show();
    }
}
