import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;


public class StudentDAO {

    public boolean addStudent(String name, String rollNo,
                              String email, String course, int age) {

        String sql = "INSERT INTO student (name, roll_no, email, course, age) VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBconnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setString(2, rollNo);
            ps.setString(3, email);
            ps.setString(4, course);
            ps.setInt(5, age);

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            return false;
        }
    }
    public void displayStudents() {
    String sql = "SELECT * FROM student";

    try (Connection con = DBconnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql);
         java.sql.ResultSet rs = ps.executeQuery()) {

        while (rs.next()) {
            System.out.println("ID: " + rs.getInt("id"));
            System.out.println("Name: " + rs.getString("name"));
            System.out.println("Roll No: " + rs.getString("roll_no"));
            System.out.println("Email: " + rs.getString("email"));
            System.out.println("Course: " + rs.getString("course"));
            System.out.println("Age: " + rs.getInt("age"));
            System.out.println("-------------------");
        }

    } catch (Exception e) {
        System.out.println("Error: " + e.getMessage());
    }
}
public boolean updateStudent(String rollNo, String newCourse) {

    String sql = "UPDATE student SET course = ? WHERE roll_no = ?";

    try (Connection con = DBconnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setString(1, newCourse);
        ps.setString(2, rollNo);

        int rows = ps.executeUpdate();

        return rows > 0;

    } catch (Exception e) {
        System.out.println(e.getMessage());
        return false;
    }
}
public boolean deleteStudent(String rollNo) {

    String sql = "DELETE FROM student WHERE roll_no = ?";

    try (Connection con = DBconnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setString(1, rollNo);

        int rows = ps.executeUpdate();

        return rows > 0;

    } catch (Exception e) {
        System.out.println(e.getMessage());
        return false;
    }
}
public String[][] getAllStudents() {

    String sql = "SELECT * FROM student";
    ArrayList<String[]> list = new ArrayList<>();

    try (Connection con = DBconnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        while (rs.next()) {
            String[] row = {
                String.valueOf(rs.getInt("id")),
                rs.getString("name"),
                rs.getString("roll_no"),
                rs.getString("email"),
                rs.getString("course"),
                String.valueOf(rs.getInt("age"))
            };

            list.add(row);
        }

    } catch (Exception e) {
        System.out.println(e.getMessage());
    }

    return list.toArray(new String[0][]);
}
public String[] searchStudent(String rollNo) {

    String sql = "SELECT * FROM student WHERE roll_no = ?";

    try (Connection con = DBconnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setString(1, rollNo);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            return new String[] {
                rs.getString("id"),
                rs.getString("name"),
                rs.getString("roll_no"),
                rs.getString("email"),
                rs.getString("course"),
                rs.getString("age")
            };
        }

    } catch (Exception e) {
        System.out.println(e.getMessage());
    }

    return null;
}
}
