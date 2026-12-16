import java.sql.Connection;
import java.sql.DriverManager;


public class DBconnection {
    public static Connection getConnection()
    {
        Connection con = null;
         try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            String url = "jdbc:mysql://localhost:3306/student_db";
            String user = "root";
            String password = "";
            con =
            DriverManager.getConnection(url, user, password);
            System.out.println("Database Connected Successfully!");
         } catch (Exception e){
            System.out.println("Database Connection Failed !");
            e.printStackTrace();
         }
         return con;
    }
}
