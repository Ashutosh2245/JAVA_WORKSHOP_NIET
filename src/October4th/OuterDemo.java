//package October4th;
//class OuterDemo {
//    private int n = 200;
//    static int m = 50;
//    class InnerDemo{
//        void show(){
//            System.out.println("Num1: "+n);
//            System.out.println("Num2: "+m);
//        }
//    }
//}
//class MainDemo{
//    public static void main(String[] args) {
//        OuterDemo obj = new OuterDemo();
//        OuterDemo.InnerDemo obj1 = obj.new InnerDemo();
//        obj1.show();
//    }
//}


package October4th;
class OuterDemo {
    //private int n = 200;
    static int m = 50;
    static class InnerDemo{
        void show(){
            //System.out.println("Num1: "+n);
            System.out.println("Num2: "+m);
        }
    }
}
class MainDemo{
    public static void main(String[] args) {
        //OuterDemo obj = new OuterDemo();
        OuterDemo.InnerDemo obj1 = new OuterDemo.InnerDemo();
        obj1.show();
    }
}
