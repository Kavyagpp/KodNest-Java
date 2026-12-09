
import java.sql.*;
import java.util.*;

public class Demo3 {

    public static void main(String[] args) {
        Connection con = null;
        PreparedStatement ps = null;
        Scanner sc = new Scanner(System.in);
        String dpath = "jdbc:mysql://localhost:3306/kodnest";
        String user = "root";
        String pwd = "root";
        String sql = "insert into employee values(?,?,?,?)";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(dpath, user, pwd);
            ps = con.prepareStatement(sql);
            System.out.println("enter id, name, gender and salary");
            int id = sc.nextInt();
            String name = sc.next();
            String gender = sc.next();
            int salary = sc.nextInt();

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, gender);
            ps.setInt(4, salary);

            int nora = ps.executeUpdate();
            System.out.println(nora + "row(s) inserted");
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (con != null) {
                    con.close();
                }
                if (ps != null) {
                    ps.close();
                }
                if (sc != null) {
                    sc.close();
                }
            } catch (Exception e1) {
                e1.printStackTrace();
            }
        }

    }

}
