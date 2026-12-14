package com.techforge.jdbc;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class FeeReportDAO {

    public record StudentFeeReport(int studentId, String studentName,
                                   BigDecimal totalPaid, BigDecimal outstandingBalance) { }

    public record PaymentModeTotal(String paymentMode, BigDecimal totalCollection) { }

    public List<StudentFeeReport> getStudentFeeReport() throws SQLException {
        String sql = "SELECT s.student_id, s.full_name, "
                + "COALESCE(SUM(fp.amount), 0) AS total_paid, "
                + "c.fees - COALESCE(SUM(fp.amount), 0) AS outstanding_balance "
                + "FROM students s JOIN courses c ON s.course_id = c.course_id "
                + "LEFT JOIN fee_payments fp ON s.student_id = fp.student_id "
                + "GROUP BY s.student_id, s.full_name, c.fees ORDER BY s.student_id";
        List<StudentFeeReport> reports = new ArrayList<>();

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                reports.add(readStudentFeeReport(rs));
            }
        }
        return reports;
    }

    public StudentFeeReport findStudentFeeReportById(int studentId) throws SQLException {
        String sql = "SELECT s.student_id, s.full_name, "
                + "COALESCE(SUM(fp.amount), 0) AS total_paid, "
                + "c.fees - COALESCE(SUM(fp.amount), 0) AS outstanding_balance "
                + "FROM students s JOIN courses c ON s.course_id = c.course_id "
                + "LEFT JOIN fee_payments fp ON s.student_id = fp.student_id "
                + "WHERE s.student_id = ? "
                + "GROUP BY s.student_id, s.full_name, c.fees";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, studentId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? readStudentFeeReport(rs) : null;
            }
        }
    }

    public List<PaymentModeTotal> getCollectionByPaymentMode() throws SQLException {
        String sql = "SELECT payment_mode, SUM(amount) AS total_collection "
                + "FROM fee_payments GROUP BY payment_mode ORDER BY payment_mode";
        List<PaymentModeTotal> totals = new ArrayList<>();

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                totals.add(new PaymentModeTotal(rs.getString("payment_mode"),
                        rs.getBigDecimal("total_collection")));
            }
        }
        return totals;
    }

    private StudentFeeReport readStudentFeeReport(ResultSet rs) throws SQLException {
        return new StudentFeeReport(rs.getInt("student_id"), rs.getString("full_name"),
                rs.getBigDecimal("total_paid"), rs.getBigDecimal("outstanding_balance"));
    }
}
