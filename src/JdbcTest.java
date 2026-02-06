import java.sql.Connection;
import java.sql.DriverManager;

public class JdbcTest {
    public static void main(String[] args) throws Exception {
        Connection c = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/course_registration",
                "root",
                "801208401352"
        );
        System.out.println("CONNECTED");
    }
}
