
// OVERRIDING -->>> using non-static method (Hiding, compile time, reference type se decide )

//package DAY5;
//class Parent {
//    public void display (int a, int b){
//        int c = a+b;
//        System.out.println("Sum: "+c);
//    }
//    public void show(){
//        System.out.println("I'm in parent class.");
//    }
//}
//class child extends Parent{
//    //@Override
//    public void display(int a, int b){
//        int c = a*b;
//        System.out.println("Multiplication: "+c);
//    }
//    //@Override
//    public void show(){
//        System.out.println("I'm in child class.");
//    }
//}
//class Overriding{
//    public static void main(String[] args) {
//        Parent obj = new child();
//        obj.display(3,5);
//        obj.show();
//    }
//}


// METHOD 2 -->> static method (Overriding -->> runtime, object type se decide)
package DAY5;
class Parent {
    public static void display(int a, int b) {   // ✔ static method
        int c = a + b;
        System.out.println("Sum: " + c);
    }
    public void show() {   // ✔ non-static method
        System.out.println("I'm in parent class.");
    }
}
class Child extends Parent {
    //@Override  ❌ static methods ko override nahi karte, hide karte hain.
    public static void display(int a, int b) {   // ✔ hides Parent's method
        int c = a * b;
        System.out.println("Multiplication: " + c);
    }

    @Override
    public void show() {   // ✔ non-static method properly overridden
        System.out.println("I'm in child class.");
    }
}

class Overriding {
    public static void main(String[] args) {
        Parent obj = new Child();   // reference = Parent, object = Child
        obj.display(3, 5);   // ❌ static method → hiding (Parent’s method chalega)
        obj.show();          // ✔ non-static method → overriding (Child’s method chalega)
    }
}
