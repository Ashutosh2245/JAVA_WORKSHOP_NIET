package October4th;
class Animal{
    void eatSomething(){
        System.out.println("Eating Something");
    }
}
class Dog extends Animal{
    @Override
    void eatSomething(){
        System.out.println("Eating Foods");
    }
}
public class TestAnnotation1 {
    public static void main(String[] args) {
        Animal a = new Dog();
        a.eatSomething();
    }
}
