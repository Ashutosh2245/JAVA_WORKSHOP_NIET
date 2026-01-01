package DAY10;
class SleepDemo extends Thread{
    public void run(){
        for (int i = 1; i <= 10 ; i++) {
            System.out.println("Child thread: "+i);
            try{
                Thread.sleep(5000);
            }
            catch(Exception e){
                e.printStackTrace();
            }
        }
    }
    public static void main(String[] args) {
        SleepDemo obj = new SleepDemo();
        obj.start();
        for (int i = 0; i <= 10 ; i++) {
            System.out.println("Main thread: "+i);
            try{
                Thread.sleep(50);
            }
            catch(Exception e){
                e.printStackTrace();
            }
        }
    }
}

