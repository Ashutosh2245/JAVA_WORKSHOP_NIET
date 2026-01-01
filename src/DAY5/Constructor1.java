package DAY5;
class Student {
    String name;
    int age;

    // Non-parameterized constructor
    public Student() {
        name = "Ashu";
        age = 19;
        System.out.println("Non-parameterized constructor called.");
    }

    // Parameterized constructor
    public Student(String name, int age) {
        this.name = name;
        this.age = age;
        System.out.println("Parameterized constructor called.");
    }

    public void display() {
        System.out.println("Name: " + name + "\nAge: " + age);
    }
}

public class Constructor1 {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.display();
        Student s2 = new Student("Ashutosh", 20);
        s2.display();
    }
}
