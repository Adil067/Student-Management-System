import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {

    // ADD a new student
    public void addStudent(Student student) {
        String sql = "INSERT INTO students (name, roll_number, marks, grade) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, student.getName());
            stmt.setString(2, student.getRollNumber());
            stmt.setDouble(3, student.getMarks());
            stmt.setString(4, student.getGrade());
            stmt.executeUpdate();
            System.out.println("✅ Student added successfully!");

        } catch (Exception e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }

    // VIEW all students
    public List<Student> getAllStudents() {
        List<Student> list = new ArrayList<>();
        String sql = "SELECT * FROM students";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Student s = new Student(
                        rs.getString("name"),
                        rs.getString("roll_number"),
                        rs.getDouble("marks")
                );
                s.setId(rs.getInt("id"));
                list.add(s);
            }

        } catch (Exception e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
        return list;
    }

    // SEARCH by roll number
    public Student searchByRoll(String roll) {
        String sql = "SELECT * FROM students WHERE roll_number = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, roll);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                Student s = new Student(
                        rs.getString("name"),
                        rs.getString("roll_number"),
                        rs.getDouble("marks")
                );
                s.setId(rs.getInt("id"));
                return s;
            }

        } catch (Exception e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
        return null;
    }

    // UPDATE marks
    public void updateMarks(String roll, double newMarks) {
        String grade = calculateGrade(newMarks);
        String sql = "UPDATE students SET marks = ?, grade = ? WHERE roll_number = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setDouble(1, newMarks);
            stmt.setString(2, grade);
            stmt.setString(3, roll);
            int rows = stmt.executeUpdate();
            if (rows > 0) System.out.println("✅ Marks updated successfully!");
            else System.out.println("❌ Student not found!");

        } catch (Exception e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }

    // DELETE a student
    public void deleteStudent(String roll) {
        String sql = "DELETE FROM students WHERE roll_number = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, roll);
            int rows = stmt.executeUpdate();
            if (rows > 0) System.out.println("✅ Student deleted successfully!");
            else System.out.println("❌ Student not found!");

        } catch (Exception e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }

    private String calculateGrade(double marks) {
        if (marks >= 90) return "A+";
        else if (marks >= 75) return "A";
        else if (marks >= 60) return "B";
        else if (marks >= 45) return "C";
        else return "F";
    }
}