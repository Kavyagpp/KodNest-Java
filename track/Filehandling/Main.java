
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class Main {

    public static void main(String[] args) throws IOException {
        String path1 = "D:\\Java\\input.txt";
        String path2 = "D:\\Java\\output.txt";
        FileInputStream fis = new FileInputStream(path1);
        FileOutputStream fos = new FileOutputStream(path2);

        int data;
        while ((data = fis.read()) != -1) {
            fos.write(data);
        }
        System.out.println("Successfull.........");
        fis.close();
        fos.close();
    }
}
