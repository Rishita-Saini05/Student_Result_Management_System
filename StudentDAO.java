import java.sql.*;
import java.util.*;

public class StudentDAO {

    public void addStudent(Student s) {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(
               "INSERT INTO student(name, course) VALUES(?, ?)"
             )) {

            pst.setString(1, s.getName());
            pst.setString(2, s.getCourse());
            pst.executeUpdate();

            System.out.println("Student Added!");

        } catch (Exception e) { e.printStackTrace(); }
    }

    public void showStudents() {
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM student")) {

            while (rs.next()) {
                System.out.println(
                    rs.getInt(1) + " | " +
                    rs.getString(2) + " | " +
                    rs.getString(3)
                );
            }

        } catch (Exception e) { e.printStackTrace(); }
    }
}
