package DAY10;
class Table {
    synchronized void printTable(int n){
        //void printTable(int n)
        for (int i = 0; i <= 10; i++) {
            System.out.println(n*i);
            try{
                Thread.sleep(500);
            }
            catch (Exception e){
                System.out.println(e);
            }
        }
    }
}
class MyThread7 extends Thread {
    Table t;
    MyThread7(Table t){
        this.t = t;
    }
    public void run(){
        t.printTable(5);
    }
}
class MyThread8 extends Thread{
    Table t;
    MyThread8(Table t){
        this.t = t;
    }
    public void run(){
        t.printTable(100);
    }
}
public  class Table1{
    public static void main(String[] args) {
        Table obj = new Table();
        MyThread7 obj1 = new MyThread7(obj);
        MyThread8 obj2 = new MyThread8(obj);
        obj1.start();
        obj2.start();


    }
}