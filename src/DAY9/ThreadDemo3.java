package DAY9;
class ThreadDemo3 implements Runnable{
    public void run(){
        System.out.println("Child thread called");
    }
    public static void main(String[] args) {
        Thread1 obj = new Thread1();
        Thread th = new Thread(obj);
        System.out.println("Main thread called");
        th.start();
        System.out.println("End of main thread");
    }
}
