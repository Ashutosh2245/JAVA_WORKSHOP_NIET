/*package DAY9;
class MyName implements Runnable {
    public void run() {
        for (int i = 1; i <= 10; i++)
            System.out.println(Thread.currentThread().getName());
    }
}
public class Main {
    public static void main(String[] args) {
        Thread t1 = new Thread(new MyName(), "Ashutosh");
        t1.start();
    }
}*/



/*
package DAY9;
class MyName extends Thread {
    public void run() {
        for (int i = 1; i <= 10; i++) {
            System.out.println(getName());
        }
    }
}
public class Main {
    public static void main(String[] args) {
        MyName t1 = new MyName();
        t1.setName("Ashutosh");
        t1.start();
    }
}
*/


package DAY9;
class MyName implements Runnable {
    public void run() {
        for (int i = 1; i <= 10; i++)
            System.out.println("Ashutosh");
    }
}
public class Main {
    public static void main(String[] args) {
        MyName obj  = new MyName();
        obj.run();
        MyName obj2 = new MyName();
        Thread t1 = new Thread(obj2);
        t1.start();
    }
}

