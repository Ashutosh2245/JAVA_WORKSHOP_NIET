package DAY10;
class MyThread5 extends Thread{
    public void run(){
        for (int i = 0; i <=10 ; i++) {
            System.out.println("Child Thread: "+i);
            try{
                Thread.sleep(1000);
            }
            catch (Exception e){
                e.printStackTrace();
            }
        }
    }
    public static void main(String[] args) {
        MyThread5 obj = new MyThread5();
        obj.start();
        try{
            obj.join();
        }
        catch (Exception e){
            e.printStackTrace();
        }
        System.out.println("Main Thread");
    }
}

