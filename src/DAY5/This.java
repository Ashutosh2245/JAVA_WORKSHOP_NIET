package DAY5;
class Students{
    String name, dob;
    public Students(String name, String dob){
        this.name = name;
        this.dob = dob;
    }
}
class Employee extends Students{
    int id;
    public Employee(int id, String name, String dob){
        super(name,dob);
        this.id = id;
    }
    public void display(){
        System.out.println("Id: "+id);
        System.out.println("Name: "+name);
        System.out.println("DOB: "+dob);
    }
}
public class This {
    public static void main(String[] args) {
        Employee emp = new Employee(101,"Ashutosh","22/04/2005");
        emp.display();

    }
}