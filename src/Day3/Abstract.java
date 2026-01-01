package Day3;
abstract class Animal{
    public abstract void sound();

    void sleep(){
        System.out.println("This animal is sleeping");
    }
}
class Dog extends Animal{
    public void sound(){
        System.out.println("Dog is barking");
    }
}
class Cat extends Animal{
    public void sound(){
        System.out.println("Meow Meow");
    }
}
public class Abstract {
    public static void main(String[] args) {
        Animal a1 = new Dog();  // reference of Animal, object of Dog
        a1.sound();
        a1.sleep();

        Animal a2 = new Cat();  // reference of Animal, object of Cat
        a2.sound();
        a2.sleep();
    }
}
