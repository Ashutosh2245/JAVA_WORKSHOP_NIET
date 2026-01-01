package Day3;
public class defaultConstructor {
    public static void main(String[] args) {
        Car c1 = new Car();
        System.out.println(c1.brand +" "+ c1.year);

    }
}
class Car{
    String brand;
    int year;

    Car(){
        brand = "Tata";
        year = 2025;
    }
}
