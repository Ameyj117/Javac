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

@WebServlet("/student-form")
public class StudentFormServlet extends HttpServlet {
    private final StudentDAO studentDAO = new StudentDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int id = parseId(request.getParameter("id"));
        if (id < 1) {
            showError(request, response, HttpServletResponse.SC_BAD_REQUEST, "Enter a valid student ID to edit a student.");
            return;
        }
        try {
            Student student = studentDAO.findById(id);
            if (student == null) {
                showError(request, response, HttpServletResponse.SC_NOT_FOUND, "We couldn’t find that student. The record may have been removed.");
                return;
            }
            request.setAttribute("student", student);
            request.getRequestDispatcher("/WEB-INF/views/student-form.jsp").forward(request, response);
        } catch (SQLException e) {
            getServletContext().log("Could not load student for editing", e);
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Could not load the student.");
        }
    }

    static void showError(HttpServletRequest request, HttpServletResponse response, int status, String message)
            throws ServletException, IOException {
        response.setStatus(status);
        request.setAttribute("error", message);
        request.getRequestDispatcher("/WEB-INF/views/student-error.jsp").forward(request, response);
    }

    static int parseId(String value) {
        try { return Integer.parseInt(value); } catch (NumberFormatException | NullPointerException e) { return -1; }
    }
}
