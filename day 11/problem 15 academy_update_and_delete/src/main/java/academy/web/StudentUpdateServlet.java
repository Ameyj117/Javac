package academy.web;

import academy.dao.StudentDAO;
import academy.model.Student;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;
import java.util.regex.Pattern;

@WebServlet("/student-update")
public class StudentUpdateServlet extends HttpServlet {
    private static final Pattern EMAIL = Pattern.compile("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$");
    private final StudentDAO studentDAO = new StudentDAO();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        int id = StudentFormServlet.parseId(request.getParameter("id"));
        if (id < 1) { StudentFormServlet.showError(request, response, HttpServletResponse.SC_BAD_REQUEST, "Enter a valid student ID to update a student."); return; }
        String fullName = trim(request.getParameter("fullName"));
        String email = trim(request.getParameter("email"));
        String ageText = trim(request.getParameter("age"));
        String course = trim(request.getParameter("course"));
        String error = null;
        int age = -1;
        if (fullName.isBlank() || email.isBlank() || ageText.isBlank() || course.isBlank()) error = "Please fill in every field.";
        else if (!EMAIL.matcher(email).matches()) error = "Enter a valid email address.";
        else {
            try { age = Integer.parseInt(ageText); if (age < 15 || age > 100) error = "Age must be between 15 and 100."; }
            catch (NumberFormatException e) { error = "Age must be a whole number between 15 and 100."; }
        }
        if (error != null) { showForm(request, response, id, fullName, email, ageText, course, error); return; }
        try {
            if (!studentDAO.update(id, fullName, email, age, course)) {
                StudentFormServlet.showError(request, response, HttpServletResponse.SC_NOT_FOUND, "We couldn’t find that student. The record may have been removed."); return;
            }
            response.sendRedirect(request.getContextPath() + "/students");
        } catch (SQLException e) {
            getServletContext().log("Could not update student", e);
            if ("23000".equals(e.getSQLState())) {
                showForm(request, response, id, fullName, email, ageText, course, "That email address is already used by another student.");
            } else {
                showForm(request, response, id, fullName, email, ageText, course, "We could not update the student. Check the database connection and try again.");
            }
        }
    }

    private void showForm(HttpServletRequest request, HttpServletResponse response, int id, String fullName,
                          String email, String age, String course, String error) throws ServletException, IOException {
        try {
            Student student = studentDAO.findById(id);
            if (student == null) { StudentFormServlet.showError(request, response, HttpServletResponse.SC_NOT_FOUND, "We couldn’t find that student. The record may have been removed."); return; }
            request.setAttribute("student", student);
            request.setAttribute("fullName", fullName);
            request.setAttribute("email", email);
            request.setAttribute("age", age);
            request.setAttribute("course", course);
            request.setAttribute("error", error);
            request.getRequestDispatcher("/WEB-INF/views/student-form.jsp").forward(request, response);
        } catch (SQLException e) {
            getServletContext().log("Could not reload student form", e);
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Could not reload the student form.");
        }
    }

    private static String trim(String value) { return value == null ? "" : value.trim(); }
}
