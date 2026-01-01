package October4th;
class TestClass {
    @MyAnnotation(author = "Ashutosh", date = "04-10-2025", version = 2)
    void myMethod() {
        System.out.println("Executing myMethod");
    }
    @MyAnnotation(date = "04-10-2025")
    void anotherMethod() {
        System.out.println("Executing anotherMethod");
    }
}
