package FileHandlingSEPT27;
import java.io.*;
public class ByteInputArrayStreamDemo {
    public static void main(String[] args) throws IOException{
        byte[] data = {65,66,67,68};
        ByteArrayInputStream bais = new ByteArrayInputStream(data);
        int ch;
        while((ch= bais.read())!=-1){
            System.out.print((char)ch+" ");
        }
        bais.close();
    }
}
