package academy.web;

import academy.dao.StudentDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/students")
public class StudentListServlet extends HttpServlet {
    private final StudentDAO studentDAO = new StudentDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            String keyword = request.getParameter("keyword");
            request.setAttribute("keyword", keyword == null ? "" : keyword);
            request.setAttribute("students", studentDAO.findByKeyword(keyword));
            request.getRequestDispatcher("/WEB-INF/views/students.jsp").forward(request, response);
        } catch (SQLException e) {
            getServletContext().log("Could not load students", e);
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            request.setAttribute("error", "We could not load the student list. Check the database connection and try again.");
            request.getRequestDispatcher("/WEB-INF/views/students.jsp").forward(request, response);
        }
    }
}
