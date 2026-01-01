package DAY10;
class EvenThread extends Thread {
    public void run() {
        for (int i = 0; i <= 100; i +=2) {
            System.out.println("Even: " + i);
            try {
                Thread.sleep(100);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
class OddThread extends Thread {
    public void run() {
        for (int i = 1; i <= 100; i += 2) {
            System.out.println("Odd: " + i);
            try {
                Thread.sleep(100);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}

public class EvenAndOdd2 {
    public static void main(String[] args) {
        EvenThread obj1 = new EvenThread();
        OddThread obj2 = new OddThread();
        Thread t1 = new Thread(obj1);
        Thread t2 = new Thread(obj2);
        t1.start();
        t2.start();
    }
}
