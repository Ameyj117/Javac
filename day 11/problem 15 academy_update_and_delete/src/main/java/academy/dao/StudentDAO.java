package academy.dao;

import academy.config.Database;
import academy.model.Student;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {
    public Student findById(int studentId) throws SQLException {
        String sql = "SELECT student_id, full_name, email, age, course FROM students WHERE student_id = ?";
        try (Connection connection = Database.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, studentId);
            try (ResultSet result = statement.executeQuery()) {
                if (!result.next()) return null;
                return new Student(result.getInt("student_id"), result.getString("full_name"),
                        result.getString("email"), result.getInt("age"), result.getString("course"));
            }
        }
    }

    public boolean update(int studentId, String fullName, String email, int age, String course) throws SQLException {
        String sql = "UPDATE students SET full_name = ?, email = ?, age = ?, course = ? WHERE student_id = ?";
        try (Connection connection = Database.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, fullName);
            statement.setString(2, email);
            statement.setInt(3, age);
            statement.setString(4, course);
            statement.setInt(5, studentId);
            int changed = statement.executeUpdate();
            return changed > 0 || findById(studentId) != null;
        }
    }

    public boolean delete(int studentId) throws SQLException {
        String sql = "DELETE FROM students WHERE student_id = ?";
        try (Connection connection = Database.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, studentId);
            return statement.executeUpdate() > 0;
        }
    }

    public void insert(String fullName, String email, int age, String course) throws SQLException {
        String sql = "INSERT INTO students (full_name, email, age, course) VALUES (?, ?, ?, ?)";
        try (Connection connection = Database.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, fullName);
            statement.setString(2, email);
            statement.setInt(3, age);
            statement.setString(4, course);
            statement.executeUpdate();
        }
    }

    public List<Student> findAll() throws SQLException {
        return findMatching(null);
    }

    public List<Student> findByKeyword(String keyword) throws SQLException {
        if (keyword == null || keyword.isBlank()) {
            return findAll();
        }
        return findMatching(keyword);
    }

    private List<Student> findMatching(String keyword) throws SQLException {
        boolean searching = keyword != null && !keyword.isBlank();
        String sql = "SELECT student_id, full_name, email, age, course FROM students"
                + (searching ? " WHERE full_name LIKE ? ESCAPE '\\\\' OR course LIKE ? ESCAPE '\\\\'" : "")
                + " ORDER BY student_id DESC";
        List<Student> students = new ArrayList<>();
        try (Connection connection = Database.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            if (searching) {
                String pattern = "%" + escapeLike(keyword.trim()) + "%";
                statement.setString(1, pattern);
                statement.setString(2, pattern);
            }
            try (ResultSet results = statement.executeQuery()) {
                while (results.next()) {
                    students.add(new Student(
                            results.getInt("student_id"),
                            results.getString("full_name"),
                            results.getString("email"),
                            results.getInt("age"),
                            results.getString("course")));
                }
            }
        }
        return students;
    }

    private String escapeLike(String value) {
        return value.replace("\\", "\\\\").replace("%", "\\%").replace("_", "\\_");
    }
}
