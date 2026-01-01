package DAY8;
interface First {
    void show();
}
interface Second {
    void display();
}
class MyClass {
    public void display() {
        System.out.println("Hello from MyClass");
    }
}
class Example extends MyClass implements First, Second {
    @Override
    public void show() {
        System.out.println("Hello from Overriding.");
    }
    public void display1() {
        System.out.println("Hello from display1");
    }
    public void message() {
        System.out.println("Good Job.");
    }
}
public class DemoInterface {
    public static void main(String[] args) {
        Example obj = new Example();
        obj.show();
        obj.display();
        obj.message();
        obj.display1();
    }
}
