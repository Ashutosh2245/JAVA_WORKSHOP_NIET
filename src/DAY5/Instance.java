package DAY5;
class Students1{
    String name, section;
    int age;
    public static void course(){
        System.out.println("Course: B.Tech");
    }
    public Students1(String name, int age, String section){
        this.name = name;
        this.age = age;
        this.section = section;
    }
    public void details(){
        System.out.println("Name: "+name+"\nAge: "+age+"\nSection: "+section);
    }

}
public class Instance {
    public static void main(String[] args) {
        Students1 s1 = new Students1("Ashutosh",20,"A");
        s1.details();
        Students1.course();
        Students1 s2 = new Students1("Aditya",20,"A");
        s2.details();
        Students1.course();
    }
}
