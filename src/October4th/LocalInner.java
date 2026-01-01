package October4th;
public class LocalInner {
    private String name = "Ashutosh";
    void show(){
        class Local{
            void message(){
                System.out.println("Name: "+name);
            }
        }
        Local obj = new Local();
        obj.message();
    }
}
class Main{
    public static void main(String[] args) {
        LocalInner obj1 = new LocalInner();
        obj1.show();
    }
}