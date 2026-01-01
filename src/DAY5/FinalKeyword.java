/*package DAY5;
class Fitness{
    public void show(){
        System.out.println("Called in parent class");
    }
}
class Aditya extends Fitness{
    public void show(){
        System.out.println("Called in child class");
    }
}
public class FinalKeyword {
    public static void main(String[] args) {
        Fitness obj = new Aditya();
        obj.show();
    }
}*/
// OUTPUT --->> Called in child class

// Final Keyword
package DAY5;
class Fitness{
    public final void show(){
        System.out.println("Called in parent class");
    }
}
class Aditya extends Fitness{
    //public void show(){
        //System.out.println("Called in child class");
    }
//}

// This public void show of child class will give error because we have used final keyword in parent class
// Can not use overriding after final
public class FinalKeyword {
    public static void main(String[] args) {
        Fitness obj = new Aditya();
        obj.show();
    }
}