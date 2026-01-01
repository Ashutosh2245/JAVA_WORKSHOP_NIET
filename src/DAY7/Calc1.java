package DAY7;
import java.util.*;
public class Calc1 {
    int n, m, result;
    public Calc1 (int n,int m){
        this.n = n;
        this.m = m;
    }
    public void divide(){
        try{
            if(n>m) result = n/m;
            else result = m/n;
            System.out.println("Result: "+result);
        }
        catch (ArithmeticException ar){
            System.out.println(ar.toString());
        }
        catch (Exception e) {
            System.out.println("Error");
            System.out.println(e.toString());
            e.printStackTrace();
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int n = sc.nextInt();
        System.out.print("Enter second number: ");
        int m = sc.nextInt();
        Calc1 c = new Calc1(n,m);
        c.divide();

    }
}
