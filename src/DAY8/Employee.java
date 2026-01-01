package DAY8;
interface Pay {
    void calculateSalary();
}
interface EmployeeDetails {
    void display();
}
class Employee1 implements Pay, EmployeeDetails {
    public String name;
    public int workHour;
    public int ratePerHour;
    public Employee1(String name, int workHour, int ratePerHour) {
        this.name = name;
        this.workHour = workHour;
        this.ratePerHour = ratePerHour;
    }
    @Override
    public void calculateSalary() {
        int salary = workHour * ratePerHour;
        System.out.println("Salary: "+ salary);
    }
    @Override
    public void display() {
        System.out.println("Employee Name: " + name);
        System.out.println("Hours Worked: " + workHour);
        System.out.println("Rate per Hour: " + ratePerHour);
    }
}
public class Employee {
    public static void main(String[] args) {
        Employee1 emp = new Employee1("Ashutosh", 40, 500);
        emp.display();
        emp.calculateSalary();
    }
}
