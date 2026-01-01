package FileHandlingSEPT27;
import java.io.ByteArrayOutputStream;
public class ByteArrayOutputStreamDemo {
    public static void main(String[] args) {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        String msg = "Hallo java streams!!";
        baos.write(msg.getBytes(), 0, msg.getBytes().length);
        String result = baos.toString();
        System.out.println("Message: " + result);
    }
}
