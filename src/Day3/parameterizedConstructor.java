package Day3;
public class parameterizedConstructor {
    public static void main(String[] args) {
        Student s1 = new Student("Ashutosh",70);
        Student s2 = new Student("Aditya",24);
        System.out.println(s1.name+" "+s1.roll);
        System.out.println(s2.name+" "+s2.roll);
    }
}
class Student{
    String name;
    int roll;

    Student(String s, int r){
        roll=r;
        name=s;
    }
}
