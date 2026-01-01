// Anonymous

//package DAY5;
//interface Drawable{
//    void draw();
//}
//public class Lambda {
//    public static void main(String[] args) {
//        int width = 10;
//        Drawable d = new Drawable() {
//            @Override
//            public void draw() {
//                System.out.println("Drawing: "+width);
//            }
//        };
//        d.draw();
//    }
//}


// LAMBDA
package DAY5;
interface Drawable{
    void draw();
}
public class Lambda{
    public static void main(String[] args) {
        int width = 10;
        Drawable d = () -> System.out.println("Drawing: "+width);
        d.draw();
    }
}
