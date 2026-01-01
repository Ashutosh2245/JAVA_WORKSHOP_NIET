package DAY4;
public class Employee {
    int id;
    String name;
    public Employee(){
        id = 1;
        name = "Ashutosh";
    }
    public Employee(int i, String n){
        id = i;
        name = n;
    }
    public void display(){
        System.out.println("Id: "+id);
        System.out.println("Name: "+name);
    }

    public static void main(String[] args) {
        Employee e = new Employee();
        Employee e1 = new Employee(100,"Aditya");
        e.display();
        e1.display();
    }
}
