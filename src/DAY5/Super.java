
 //OVERRIDING -->>> using non-static method (Hiding, compile time, reference type se decide )
package DAY5;
class Parents {
    public void display (int a, int b){
        int c = a+b;
        System.out.println("Sum: "+c);
    }
    public void show(){
        System.out.println("I'm in parent class.");
    }
}
class Children extends Parents{
    //@Override
    public void display(int a, int b){
        super.display(a,b);
        int c = a*b;
        System.out.println("Multiplication: "+c);
        super.display(a,b);
    }
    //@Override
    public void show(){
        super.show();
        System.out.println("I'm in child class.");
        super.show();
    }
}
class Super{
    public static void main(String[] args) {
        Parents obj = new Children(); //Reference parent object children.
        obj.display(3,5);
        obj.show();
    }
}
