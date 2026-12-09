
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.*;

public class Demo2 {

    public static void main(String[] args) {
        Connection con = null;
        PreparedStatement ps = null;
        Scanner scan = new Scanner(System.in);
        ResultSet res = null;
        String dpath = "com.mysql.cj.jdbc.Driver";
        String url = "jdbc:mysql://localhost:3306/kodnest";
        String user = "root";
        String pass = "root";
        String sql = "select * from student where sid = ?";

        try {
            Class.forName(dpath);
            con = DriverManager.getConnection(url, user, pass);
            ps = con.prepareStatement(sql);
            System.out.println("Enter SID to fetch the data: ");
            int uid = scan.nextInt();
            ps.setInt(1, uid);
            res = ps.executeQuery();

            if (res.next()) {
                System.out.println(res.getInt(1) + " " + res.getString(2) + " " + res.getInt(3));
            } else {
                System.out.println("Invalid id: " + uid);
            }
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
                if (res != null) {
                    res.close();
                }
                if (scan != null) {
                    scan.close();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

    }
}
