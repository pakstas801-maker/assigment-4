import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class RegistrationSystem {

    public void register(Student student, Course course) {

        String sql =
                "INSERT INTO registrations " +
                        "(student_name, student_id, course_name, day, time) " +
                        "VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, student.getName());
            ps.setString(2, student.getId());
            ps.setString(3, course.getCourseName());
            ps.setString(4, course.getDay());
            ps.setString(5, course.getTime());

            int rows = ps.executeUpdate();
            System.out.println("✔ Saved to MySQL (rows inserted: " + rows + ")\n");

        } catch (SQLException e) {
            System.out.println("❌ Database error");
            e.printStackTrace();
        }
    }

    public void showRegistrations() {

        String sql = "SELECT * FROM registrations";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n--- All Registrations (from MySQL) ---");

            while (rs.next()) {
                System.out.println(
                        "Student: " + rs.getString("student_name") +
                                " | ID: " + rs.getString("student_id") +
                                " | Course: " + rs.getString("course_name") +
                                " | Day: " + rs.getString("day") +
                                " | Time: " + rs.getString("time")
                );
            }
            System.out.println();

        } catch (SQLException e) {
            System.out.println("❌ Database error");
            e.printStackTrace();
        }
    }
}
