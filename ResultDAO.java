import java.sql.*;

public class ResultDAO {

    public void addResult(Result r) {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(
                 "INSERT INTO result(student_id, marks, grade) VALUES(?, ?, ?)"
             )) {

            pst.setInt(1, r.getStudentId());
            pst.setInt(2, r.getMarks());
            pst.setString(3, r.getGrade());
            pst.executeUpdate();

            System.out.println("Result Added!");

        } catch (Exception e) { e.printStackTrace(); }
    }

    public void showResults() {
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM result")) {

            while (rs.next()) {
                System.out.println(
                    rs.getInt(1) + " | " +
                    rs.getInt(2) + " | " +
                    rs.getInt(3) + " | " +
                    rs.getString(4)
                );
            }

        } catch (Exception e) { e.printStackTrace(); }
    }
}
