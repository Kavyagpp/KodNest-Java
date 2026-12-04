
import java.io.FileReader;
import java.io.FileWriter;

public class Filereaderwriter {

    public static void main(String[] args) {
        String path1 = "D:\\Java\\input.txt";
        String path2 = "D:\\Java\\output.txt";

        FileReader fr = null;
        FileWriter fw = null;

        System.out.println("SuccessFul///////////");
        try {
            fr = new FileReader(path1);
            fw = new FileWriter(path1);

            int data;

            while ((data = fr.read()) != -1) {
                fw.write(data);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (fr != null) {
                    fr.close();
                }
                if (fw != null) {
                    fw.close();
                }

            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }
}
