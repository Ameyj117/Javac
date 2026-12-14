
package com.techforge.jdbc;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static StudentDAO dao = new StudentDAO();
    static FeeReportDAO feeReportDAO = new FeeReportDAO();

    static String getText(String message) {
        while (true) {
            System.out.print(message);
            String value = sc.nextLine().trim();

            if (!value.isEmpty()) {
                return value;
            }

            System.out.println("Field cannot be empty!");
        }
    }

    static int getNumber(String message) {
        while (true) {
            try {
                System.out.print(message);
                int value = Integer.parseInt(sc.nextLine());

                if (value <= 0) {
                    System.out.println("Enter a positive number!");
                    continue;
                }

                return value;

            } catch (NumberFormatException e) {
                System.out.println("Enter numeric values only!");
            }
        }
    }

    static void addStudent() {
        try {
            String name = getText("Enter Student Name: ");
            String email = getText("Enter Email: ");
            String phone = getText("Enter Phone: ");
            int age = getNumber("Enter Age: ");
            int courseId = getNumber("Enter Course ID: ");

            if (age > 120) {
                System.out.println("Invalid age!");
                return;
            }

            if (!email.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$")) {
                System.out.println("Invalid email format!");
                return;
            }

            Student s = new Student(
                name, email, phone, age, courseId
            );

            dao.addStudent(s);

        } catch (SQLException e) {
            handleSQLException(e);
        }
    }

    static void displayStudents() {
        try {
            List<Student> list = dao.getAllStudents();

            if (list.isEmpty()) {
                System.out.println("No student records found!");
                return;
            }

            System.out.println("\n========== STUDENT RECORDS ==========");

            for (Student s : list) {
                System.out.println("ID       : " + s.getStudentId());
                System.out.println("Name     : " + s.getFullName());
                System.out.println("Email    : " + s.getEmail());
                System.out.println("Phone    : " + s.getPhone());
                System.out.println("Age      : " + s.getAge());
                System.out.println("Course ID: " + s.getCourseId());
                System.out.println("-------------------------------------");
            }

        } catch (SQLException e) {
            handleSQLException(e);
        }
    }

    static void searchStudent() {
        try {
            int id = getNumber("Enter Student ID to search: ");

            Student s = dao.findById(id);

            if (s == null) {
                System.out.println("Student not found!");
            } else {
                System.out.println("\nStudent Found!");
                System.out.println("ID       : " + s.getStudentId());
                System.out.println("Name     : " + s.getFullName());
                System.out.println("Email    : " + s.getEmail());
                System.out.println("Phone    : " + s.getPhone());
                System.out.println("Age      : " + s.getAge());
                System.out.println("Course ID: " + s.getCourseId());
            }

        } catch (SQLException e) {
            handleSQLException(e);
        }
    }

    static void updateStudent() {
        try {
            int id = getNumber("Enter Student ID to update: ");

            Student oldStudent = dao.findById(id);

            if (oldStudent == null) {
                System.out.println("Student not found!");
                return;
            }

            System.out.println("Enter Updated Details:");

            String name = getText("Enter New Name: ");
            String email = getText("Enter New Email: ");
            String phone = getText("Enter New Phone: ");
            int age = getNumber("Enter New Age: ");
            int courseId = getNumber("Enter New Course ID: ");

            if (age > 120) {
                System.out.println("Invalid age!");
                return;
            }

            if (!email.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$")) {
                System.out.println("Invalid email format!");
                return;
            }

            Student s = new Student(
                id, name, email, phone, age, courseId
            );

            if (dao.updateStudent(s)) {
                System.out.println("Student updated successfully!");
            } else {
                System.out.println("Student not found!");
            }

        } catch (SQLException e) {
            handleSQLException(e);
        }
    }

    static void deleteStudent() {
        try {
            int id = getNumber("Enter Student ID to delete: ");

            if (dao.deleteStudent(id)) {
                System.out.println("Student deleted successfully!");
            } else {
                System.out.println("Student not found!");
            }

        } catch (SQLException e) {
            handleSQLException(e);
        }
    }

    static void displayFeeReport() {
        try {
            List<FeeReportDAO.StudentFeeReport> reports = feeReportDAO.getStudentFeeReport();
            System.out.printf("%5s  %-24s  %14s  %20s%n", "ID", "STUDENT", "TOTAL PAID", "OUTSTANDING");
            System.out.println("-----------------------------------------------------------------------");
            for (FeeReportDAO.StudentFeeReport report : reports) {
                printFeeReportRow(report);
            }

            System.out.println("\nCOLLECTION BY PAYMENT MODE");
            System.out.printf("%-20s  %16s%n", "PAYMENT MODE", "COLLECTION");
            System.out.println("----------------------------------------");
            List<FeeReportDAO.PaymentModeTotal> totals = feeReportDAO.getCollectionByPaymentMode();
            for (FeeReportDAO.PaymentModeTotal total : totals) {
                System.out.printf("%-20s  %16.2f%n", total.paymentMode(), total.totalCollection());
            }
        } catch (SQLException e) {
            handleSQLException(e);
        }
    }

    static void searchFeeReport() {
        try {
            int id = getNumber("Enter Student ID to search in fee report: ");
            FeeReportDAO.StudentFeeReport report = feeReportDAO.findStudentFeeReportById(id);
            if (report == null) {
                System.out.println("Student not found!");
                return;
            }
            System.out.printf("%5s  %-24s  %14s  %20s%n", "ID", "STUDENT", "TOTAL PAID", "OUTSTANDING");
            System.out.println("-----------------------------------------------------------------------");
            printFeeReportRow(report);
        } catch (SQLException e) {
            handleSQLException(e);
        }
    }

    private static void printFeeReportRow(FeeReportDAO.StudentFeeReport report) {
        System.out.printf("%5d  %-24s  %14.2f  %20.2f%n", report.studentId(),
                report.studentName(), report.totalPaid(), report.outstandingBalance());
    }

    static void handleSQLException(SQLException e) {
        if ("23000".equals(e.getSQLState())) {
            System.out.println(
                "Error: Duplicate email or invalid course ID!"
            );
        } else {
            System.out.println("Database Error: " + e.getMessage());
        }
    }

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== ACADEMY STUDENT MANAGEMENT =====");
            System.out.println("1. Add Student");
            System.out.println("2. List All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Fee Collection Report");
            System.out.println("7. Search Fee Report by Student ID");
            System.out.println("8. Exit");

            try {
                System.out.print("Enter Your Choice: ");
                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {

                    case 1:
                        addStudent();
                        break;

                    case 2:
                        displayStudents();
                        break;

                    case 3:
                        searchStudent();
                        break;

                    case 4:
                        updateStudent();
                        break;

                    case 5:
                        deleteStudent();
                        break;

                    case 6:
                        displayFeeReport();
                        break;

                    case 7:
                        searchFeeReport();
                        break;

                    case 8:
                        System.out.println("Thank You!");
                        break;

                    default:
                        System.out.println("Invalid Choice!");
                }

            } catch (NumberFormatException e) {
                System.out.println("Enter a valid menu number!");
                choice = 0;
            }

        } while (choice != 8);

        sc.close();
    }
}
