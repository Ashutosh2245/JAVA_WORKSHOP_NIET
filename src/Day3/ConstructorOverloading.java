package Day3;
public class ConstructorOverloading {
    public static void main(String[] args) {
        Man m1  = new Man(1, "Aditya");
        Man m2 = new Man(2,"Ashutosh",20);

        //Using direct method
        System.out.println(m1.id + " " +m1.name);
        System.out.println(m2.id +" "+m2.name+" "+m2.age) ;

        //using display method
        m1.display();
        m2.display();
    }
}
class Man{
    int id;
    String name;
    int age;

    Man (int i, String s){
        id = i;
        name = s;
    }
    Man (int i, String s, int a){ //Overloaded Constructor
        id = i;
        name = s;
        age = a;
    }
    void display(){
        System.out.println(id+" "+name+" "+age);
    }
}
