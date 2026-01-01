package DAY4;
public class PersonInheritance {
    public static void main(String[] args) {
        PersonInheritance obj = new Aditya(); // polymorphism
        obj.eat();
        play();     // static method call
        obj.sleep();

        PersonInheritance obj2 = new Ashutosh();
        obj2.eat();
        play();
        obj2.sleep();
        obj2.read();
    }

    void eat() {
        System.out.println("I'm eating");
    }

    static void play() {
        System.out.println("I'm playing");
    }

    void sleep() {
        System.out.println("I'm sleeping (from PersonInheritance).");
    }
    void read(){
        System.out.println("I'm Reading.");
    }
}

class Aditya extends PersonInheritance {
    @Override
    void sleep() {
        System.out.println("I'm sleeping (from Aditya).");
    }
}

class Ashutosh extends PersonInheritance {
    @Override
    void sleep() {
        System.out.println("I'm sleeping (from Ashutosh).");
    }

    @Override
    void read() {
        System.out.println("Ashutosh is reading.");
    }
}
