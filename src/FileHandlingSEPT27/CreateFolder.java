package FileHandlingSEPT27;
import java.io.File;
public class CreateFolder {
    public static void main(String[] args) {
        File dir = new File("BTech");
        if (!dir.exists()) {
            if (dir.mkdir()) {
                System.out.println("Directory created successfully: " + dir.getAbsolutePath());
            } else {
                System.out.println("Failed to create directory.");
            }
        } else {
            System.out.println("Directory already exists: " + dir.getAbsolutePath());
        }
    }
}
