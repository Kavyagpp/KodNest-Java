
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class Demo {

    public static void main(String[] args) {

        try {
            //step 1
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("Driver loaded successfully");

            //step 2
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/kodnest", "root", "root");
            System.out.println("Connection established successfully");

            //step 3
            Statement stmt = con.createStatement();

            //step 4
            String sql = "select * from student";
            ResultSet rs = stmt.executeQuery(sql);
            System.out.println("Query executed and retrieved result");

            while (rs.next()) {
                System.out.println(rs.getInt(1) + " " + rs.getString(2) + " " + rs.getInt(3));
            }
            con.close();

        } catch (Exception e) {

            e.printStackTrace();

        }
    }
}
