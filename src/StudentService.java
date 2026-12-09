 import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class StudentService {

    private static final String URL =
            "jdbc:mysql://localhost:3306/student_db";

    private static final String USER = "root";

    private static final String PASSWORD = System.getenv("DB_PASSWORD");

    public Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    // Add Student
    public void addStudent(Student student) {

        String sql = "INSERT INTO students (name, age, department, email) VALUES (?, ?, ?, ?)";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, student.getName());
            ps.setInt(2, student.getAge());
            ps.setString(3, student.getDepartment());
            ps.setString(4, student.getEmail());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student added successfully!");
            }

        } catch (SQLException e) {
            System.out.println("Error adding student: " + e.getMessage());
        }
    }

// View All Students
public void viewStudents() {

    String sql = "SELECT * FROM students";

    try (Connection con = getConnection();
         PreparedStatement ps = con.prepareStatement(sql);
         java.sql.ResultSet rs = ps.executeQuery()) {

        System.out.println("\n===== STUDENT RECORDS =====");

        while (rs.next()) {

            System.out.println("ID: " + rs.getInt("id"));
            System.out.println("Name: " + rs.getString("name"));
            System.out.println("Age: " + rs.getInt("age"));
            System.out.println("Department: " + rs.getString("department"));
            System.out.println("Email: " + rs.getString("email"));

            System.out.println("--------------------------");
        }

    } catch (SQLException e) {
        System.out.println("Error retrieving students: " + e.getMessage());
    }
} 
public void searchStudent(int id) {

    String sql = "SELECT * FROM students WHERE id = ?";

    try (Connection con = getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setInt(1, id);

        java.sql.ResultSet rs = ps.executeQuery();

        if (rs.next()) {

            System.out.println("\n===== STUDENT FOUND =====");

            System.out.println("ID: " + rs.getInt("id"));
            System.out.println("Name: " + rs.getString("name"));
            System.out.println("Age: " + rs.getInt("age"));
            System.out.println("Department: " + rs.getString("department"));
            System.out.println("Email: " + rs.getString("email"));

        } else {

            System.out.println("Student not found!");

        }

    } catch (SQLException e) {

        System.out.println("Error searching student: " + e.getMessage());

    }
}
public void updateStudent(int id, String name, int age,
                          String department, String email) {

    String sql = "UPDATE students SET name = ?, age = ?, department = ?, email = ? WHERE id = ?";

    try (Connection con = getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setString(1, name);
        ps.setInt(2, age);
        ps.setString(3, department);
        ps.setString(4, email);
        ps.setInt(5, id);

        int rows = ps.executeUpdate();

        if (rows > 0) {
            System.out.println("Student updated successfully!");
        } else {
            System.out.println("Student ID not found!");
        }

    } catch (SQLException e) {
        System.out.println("Error updating student: " + e.getMessage());
    }
}
public void deleteStudent(int id) {

    String sql = "DELETE FROM students WHERE id = ?";

    try (Connection con = getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setInt(1, id);

        int rows = ps.executeUpdate();

        if (rows > 0) {
            System.out.println("Student deleted successfully!");
        } else {
            System.out.println("Student ID not found!");
        }

    } catch (SQLException e) {
        System.out.println("Error deleting student: " + e.getMessage());
    }
}

}