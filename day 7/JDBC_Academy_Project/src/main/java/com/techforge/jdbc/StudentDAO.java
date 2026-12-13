
package com.techforge.jdbc;

import java.sql.*;

/** DAO class: all SQL operations for the students table. */
public class StudentDAO {

    // Display all students
    public void displayAll() {

        String sql = "SELECT student_id, full_name, email, age, course, interested_subject FROM students ORDER BY student_id";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.printf("%-8s %-20s %-28s %-5s %-18s %-20s%n",
                    "ID", "NAME", "EMAIL", "AGE", "COURSE", "INTERESTED SUBJECT");

            while (rs.next()) {
                System.out.printf("%-8d %-20s %-28s %-5d %-18s %-20s%n",
                        rs.getInt("student_id"),
                        rs.getString("full_name"),
                        rs.getString("email"),
                        rs.getInt("age"),
                        rs.getString("course"),
                        rs.getString("interested_subject"));
            }

        } catch (SQLException e) {
            error(e);
        }
    }

    // Add student
    public void add(int id, String name, String email, int age,
                    String course, String interestedSubject) {

        String sql = "INSERT INTO students(student_id, full_name, email, age, course, interested_subject) VALUES(?,?,?,?,?,?)";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, email);
            ps.setInt(4, age);
            ps.setString(5, course);
            ps.setString(6, interestedSubject);

            System.out.println(ps.executeUpdate() + " student row(s) inserted.");

        } catch (SQLException e) {
            error(e);
        }
    }

    // Update student's course
    public void updateCourse(int id, String course) {

        String sql = "UPDATE students SET course=? WHERE student_id=?";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, course);
            ps.setInt(2, id);

            System.out.println(ps.executeUpdate() + " student row(s) updated.");

        } catch (SQLException e) {
            error(e);
        }
    }

    // Delete student
    public void delete(int id) {

        String sql = "DELETE FROM students WHERE student_id=?";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, id);

            System.out.println(ps.executeUpdate() + " student row(s) deleted.");

        } catch (SQLException e) {
            error(e);
        }
    }
    public void displayStudentsWithFeesAbove1000() {

    String sql = "SELECT s.student_id, s.full_name, s.email, s.course, c.fee " +
                 "FROM students s " +
                 "JOIN courses c ON s.course = c.course_name " +
                 "WHERE c.fee > ?";

    try (Connection c = DBConnection.getConnection();
         PreparedStatement ps = c.prepareStatement(sql)) {

        ps.setBigDecimal(1, new java.math.BigDecimal("1000"));

        try (ResultSet rs = ps.executeQuery()) {

            System.out.printf("%-10s %-22s %-28s %-18s %-10s%n",
                    "ID", "NAME", "EMAIL", "COURSE", "FEE");

            while (rs.next()) {

                System.out.printf("%-10d %-22s %-28s %-18s %-10s%n",
                        rs.getInt("student_id"),
                        rs.getString("full_name"),
                        rs.getString("email"),
                        rs.getString("course"),
                        rs.getBigDecimal("fee"));
            }
        }

    } catch (SQLException e) {
        error(e);
    }
}

    static void error(SQLException e) {
        System.out.println("SQL error: " + e.getMessage());
    }
}
