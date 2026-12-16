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
        String sql = "SELECT student_id, full_name, email, age, course FROM students ORDER BY student_id DESC";
        List<Student> students = new ArrayList<>();
        try (Connection connection = Database.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet results = statement.executeQuery()) {
            while (results.next()) {
                students.add(new Student(
                        results.getInt("student_id"),
                        results.getString("full_name"),
                        results.getString("email"),
                        results.getInt("age"),
                        results.getString("course")));
            }
        }
        return students;
    }
}
