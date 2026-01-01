package DAY9;
class Thread1 extends Thread {
    public void run() {
        System.out.println("Child thread called.");
    }
    public static void main(String[] args) {
        Thread1 obj = new Thread1();
        System.out.println("Main Thread called.");
        obj.start();
        System.out.println("End of main thread");
    }
}

