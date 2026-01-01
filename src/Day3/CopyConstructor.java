package Day3;
public class CopyConstructor {
    public static void main(String[] args) {
        Employee e1 = new Employee("Ashutosh",20);
        Employee e2 = new Employee(e1);

        System.out.println("Original: "+ e1.name+" "+e1.age);
        System.out.println("Copied: "+ e2.name+" "+e2.age);
    }
}
class Employee {
    String name;
    int age;
    // Parameterized Constructor
    Employee(String n, int a) {
        name = n;
        age = a;
    }
    // Copy Constructor
    Employee(Employee s) {
        name = s.name;
        age = s.age;
    }
}
