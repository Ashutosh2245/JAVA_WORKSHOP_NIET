package October4th;
import java.lang.reflect.Method;
public class CustomAnnotationDemo {
    public static void main(String[] args) {
        TestClass obj = new TestClass();
        obj.myMethod();
        obj.anotherMethod();

        System.out.println("\nAnnotation Details");
        Method[] methods = TestClass.class.getDeclaredMethods();

        for (Method method : methods) {
            if (method.isAnnotationPresent(MyAnnotation.class)) {
                MyAnnotation ann = method.getAnnotation(MyAnnotation.class);
                System.out.println("Method: " + method.getName());
                System.out.println("Author: " + ann.author());
                System.out.println("Date: " + ann.date());
                System.out.println("Version: " + ann.version());

            }
        }
    }
}
