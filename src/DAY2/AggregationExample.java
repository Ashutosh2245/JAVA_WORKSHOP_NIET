package DAY2;
class Teacher {
    String name;
    String subject;
    Teacher(String name, String subject) {
        this.name = name;
        this.subject = subject;
    }
    void display() {
        System.out.println("Teacher: " + name + ", Subject: " + subject);
    }
}
class Department {
    String deptName;
    Teacher teacher;
    Department(String deptName, Teacher teacher) {
        this.deptName = deptName;
        this.teacher = teacher;
    }
    void display() {
        System.out.println("Department: " + deptName);
        teacher.display();
    }
}
public class AggregationExample {
    public static void main(String[] args) {
        Teacher t1 = new Teacher("Ashutosh", "Math");
        Department d1 = new Department("Science", t1);
        d1.display();
    }
}
