package academy.web;

import academy.dao.StudentDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.regex.Pattern;

@WebServlet("/register")
public class RegisterStudentServlet extends HttpServlet {
    private static final Pattern EMAIL = Pattern.compile("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$");
    private final StudentDAO studentDAO = new StudentDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        response.sendRedirect(request.getContextPath() + "/register-form.jsp");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        Map<String, String> values = new LinkedHashMap<>();
        values.put("fullName", trim(request.getParameter("fullName")));
        values.put("email", trim(request.getParameter("email")));
        values.put("age", trim(request.getParameter("age")));
        values.put("course", trim(request.getParameter("course")));
        request.setAttribute("values", values);

        String error = validate(values);
        if (error != null) {
            request.setAttribute("error", error);
            request.getRequestDispatcher("/WEB-INF/views/register.jsp").forward(request, response);
            return;
        }

        try {
            studentDAO.insert(values.get("fullName"), values.get("email"),
                    Integer.parseInt(values.get("age")), values.get("course"));
            response.sendRedirect(request.getContextPath() + "/students");
        } catch (SQLException e) {
            getServletContext().log("Could not register student", e);
            request.setAttribute("error", "We could not save the student. Check the database connection and try again.");
            request.getRequestDispatcher("/WEB-INF/views/register.jsp").forward(request, response);
        }
    }

    private static String validate(Map<String, String> values) {
        if (values.values().stream().anyMatch(String::isBlank)) {
            return "Please fill in every field.";
        }
        if (!EMAIL.matcher(values.get("email")).matches()) {
            return "Enter a valid email address.";
        }
        try {
            int age = Integer.parseInt(values.get("age"));
            if (age < 15 || age > 100) return "Age must be between 15 and 100.";
        } catch (NumberFormatException e) {
            return "Age must be a whole number between 15 and 100.";
        }
        return null;
    }

    private static String trim(String value) {
        return value == null ? "" : value.trim();
    }
}
