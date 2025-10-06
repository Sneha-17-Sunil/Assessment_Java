import java.sql.*;

public class JDBCDemo {
    // Database connection details
    private static final String DB_URL = "jdbc:mysql://localhost:3306/student_db";
    private static final String USER = "username";
    private static final String PASS = "password";

    public static void main(String[] args) {
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;

        try {
            // Step 1: Register JDBC driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Step 2: Open a connection
            System.out.println("Connecting to database...");
            conn = DriverManager.getConnection(DB_URL, USER, PASS);

            // Step 3: Execute a query
            System.out.println("Creating statement...");
            stmt = conn.createStatement();
            String sql = "SELECT id, name, age, grade FROM students";
            rs = stmt.executeQuery(sql);

            // Step 4: Extract data from result set
            System.out.println("\nStudent Records:");
            System.out.println("ID\tName\t\tAge\tGrade");
            System.out.println("----------------------------------------");

            while (rs.next()) {
                // Retrieve by column name
                int id = rs.getInt("id");
                String name = rs.getString("name");
                int age = rs.getInt("age");
                String grade = rs.getString("grade");

                // Display values
                System.out.printf("%d\t%-15s\t%d\t%s%n", id, name, age, grade);
            }
        } catch (SQLException se) {
            // Handle errors for JDBC
            System.out.println("JDBC Error:");
            se.printStackTrace();
        } catch (Exception e) {
            // Handle errors for Class.forName
            System.out.println("Class Error:");
            e.printStackTrace();
        } finally {
            // Step 5: Close resources
            try {
                if (rs != null) rs.close();
                if (stmt != null) stmt.close();
                if (conn != null) conn.close();
            } catch (SQLException se) {
                se.printStackTrace();
            }
        }
        System.out.println("\nGoodbye!");
    }
}