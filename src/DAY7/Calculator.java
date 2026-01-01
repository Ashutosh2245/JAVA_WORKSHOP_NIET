package DAY7;
import java.util.*;
public class Calculator {
    int n1, n2;
    int result;
    public Calculator(int n1, int n2) {
        this.n1 = n1;
        this.n2 = n2;
    }
    public void divide() {
        try {
            result = n1 / n2;
            System.out.println("Division Result: " + result);
        } catch (ArithmeticException e) {
            System.out.println("Error: Cannot divide by zero!");
        } finally {
            System.out.println("Division operation completed.");
        }
    }
    public void add() {
        result = n1 + n2;
        System.out.println("Addition Result: " + result);
    }

    public void subtract() {
        result = n1 - n2;
        System.out.println("Subtraction Result: " + result);
    }

    public void multiply() {
        result = n1 * n2;
        System.out.println("Multiplication Result: " + result);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int a = sc.nextInt();
        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        Calculator calc = new Calculator(a, b);
        calc.divide();
        calc.add();
        calc.subtract();
        calc.multiply();
    }
}
