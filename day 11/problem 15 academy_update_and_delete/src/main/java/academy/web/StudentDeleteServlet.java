package academy.web;

import academy.dao.StudentDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/student-delete")
public class StudentDeleteServlet extends HttpServlet {
    private final StudentDAO studentDAO = new StudentDAO();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int id = StudentFormServlet.parseId(request.getParameter("id"));
        if (id < 1) { StudentFormServlet.showError(request, response, HttpServletResponse.SC_BAD_REQUEST, "A valid student ID is required to delete a student."); return; }
        try {
            if (!studentDAO.delete(id)) { StudentFormServlet.showError(request, response, HttpServletResponse.SC_NOT_FOUND, "We couldn’t find that student. It may already have been removed."); return; }
            response.sendRedirect(request.getContextPath() + "/students");
        } catch (SQLException e) {
            getServletContext().log("Could not delete student", e);
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "We could not delete the student. Try again.");
        }
    }
}
