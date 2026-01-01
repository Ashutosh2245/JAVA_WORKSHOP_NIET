package DAY10;
class A extends Thread{
    public void run(){
        for (int i = 0; i <= 5; i++) {
            System.out.println("Thread A: "+i);
        }
        System.out.println("End of Thread A");
    }
}
class B extends Thread{
    public void run(){
        for (int i = 0; i <= 5; i++) {
            System.out.println("Thread B: "+i);
        }
        System.out.println("End of Thread B");
    }
}
class C extends Thread{
    public void run(){
        for (int i = 0; i <= 5; i++) {
            System.out.println("Thread C: "+i);
        }
        System.out.println("End of Thread C");
    }
}
public class ThreadExample {
    public static void main(String[] args) {
        A obj = new A();
        B obj1 = new B();
        C obj2 = new C();
        System.out.println("Main Method called");
        obj.start();
        obj1.start();
        obj2.start();
    }
}
