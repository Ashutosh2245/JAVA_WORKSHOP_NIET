package DAY5;
class ThisKeyword{
    int a = 5;
    public void display(){
        int a=10;
        System.out.println("a: " + this.a);
        System.out.println("a: "+a);
    }

    public static void main(String[] args) {
        ThisKeyword obj = new ThisKeyword();
        obj.display();
    }
}

