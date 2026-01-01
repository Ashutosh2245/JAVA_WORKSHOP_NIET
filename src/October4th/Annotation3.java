package October4th;
class A {
    void m() {
        System.out.println("Hello m");
    }
    @Deprecated
    void n() {
        System.out.println("Hello n");
    }
}
public class Annotation3 {
    public static void main(String[] args) {
        A a = new A();
        a.m();
        a.n();
    }
}
