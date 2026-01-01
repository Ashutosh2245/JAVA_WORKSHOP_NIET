package DAY10;
class A1 extends Thread{
    public void run(){
        for (int i = 0; i <= 5; i++) {
            System.out.println("Thread A: "+i);
        }
        System.out.println("End of Thread A");
    }
}
class B1 extends Thread{
    public void run(){
        for (int j = 0; j <= 5; j ++) {
            System.out.println("Thread B: "+j);
        }
        System.out.println("End of Thread B");
    }
}
class C1 extends Thread{
    public void run(){
        for (int k = 0; k <= 5; k++) {
            System.out.println("Thread C: "+k);
        }
        System.out.println("End of Thread C");
    }
}
public class ThreadExample2 {
    public static void main(String[] args) {
        A1 obj = new A1();
        B1 obj1 = new B1();
        C1 obj2 = new C1();
        System.out.println("Main Method called");
        obj2.setPriority(Thread.MAX_PRIORITY);
        obj1.setPriority(Thread.NORM_PRIORITY);
        obj.setPriority(obj1.getPriority()+1);
        System.out.println("Start Thread A");
        obj.start();
        System.out.println("Start Thread B");
        obj1.start();
        System.out.println("Start Thread C");
        obj2.start();
    }
}
