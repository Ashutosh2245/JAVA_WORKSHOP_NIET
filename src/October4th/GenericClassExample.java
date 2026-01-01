package October4th;
class Box<T>{
    private T value;
    public void set(T value){
        this.value = value;
    }
    public T get(){
        return value;
    }
}
public class GenericClassExample {
    public static void main(String[] args) {
        Box<String> strBox = new Box<>();
        strBox.set("Java");
        System.out.println(strBox.get());
        Box<Integer> intBox = new Box<>();
        intBox.set(123);
        System.out.println(intBox.get());
    }
}
