package October4th;
class GenericOverload {
    public <T> void display(T value) {
        System.out.println("Generic Method 1: " + value);
    }
    public <T, U> void display(T value1, U value2) {
        System.out.println("Generic Method 2: " + value1 + ", " + value2);
    }
    public void display(int value) {
        System.out.println("Non-generic Method: " + value);
    }
}

public class Overload {
    public static void main(String[] args) {
        GenericOverload obj = new GenericOverload();

        obj.display("Hello");
        obj.display("Age", 21);
        obj.display(100);
        obj.display(45.6);
    }
}
