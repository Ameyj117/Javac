
package com.techforge.jdbc;

import java.sql.*;
import java.math.BigDecimal;

/** DAO class: all SQL operations for the courses table. */
public class CourseDAO {

    // Display all courses
    public void displayAll() {

        String sql = "SELECT course_id, course_name, fee, duration, course_description, class_name FROM courses ORDER BY course_id";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.printf("%-12s %-20s %-12s %-12s %-30s %-20s%n",
                    "COURSE ID", "COURSE NAME", "FEE", "DURATION",
                    "DESCRIPTION", "CLASS NAME");

            while (rs.next()) {

                System.out.printf("%-12d %-20s %-12s %-12d %-30s %-20s%n",
                        rs.getInt("course_id"),
                        rs.getString("course_name"),
                        rs.getBigDecimal("fee"),
                        rs.getInt("duration"),
                        rs.getString("course_description"),
                        rs.getString("class_name"));
            }

        } catch (SQLException e) {
            StudentDAO.error(e);
        }
    }

    // Add a new course
    public void add(int id, String name, double fee, int duration,
                    String description, String className) {

        String sql = "INSERT INTO courses(course_id, course_name, fee, duration, course_description, class_name) VALUES(?,?,?,?,?,?)";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setBigDecimal(3, BigDecimal.valueOf(fee));
            ps.setInt(4, duration);
            ps.setString(5, description);
            ps.setString(6, className);

            System.out.println(ps.executeUpdate() + " course row(s) inserted.");

        } catch (SQLException e) {
            StudentDAO.error(e);
        }
    }

    // Update course fee
    public void updateFee(int id, double fee) {

        String sql = "UPDATE courses SET fee=? WHERE course_id=?";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setBigDecimal(1, BigDecimal.valueOf(fee));
            ps.setInt(2, id);

            System.out.println(ps.executeUpdate() + " course row(s) updated.");

        } catch (SQLException e) {
            StudentDAO.error(e);
        }
    }

    // Delete a course
    public void delete(int id) {

        String sql = "DELETE FROM courses WHERE course_id=?";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, id);

            System.out.println(ps.executeUpdate() + " course row(s) deleted.");

        } catch (SQLException e) {
            StudentDAO.error(e);
        }
    }
}
