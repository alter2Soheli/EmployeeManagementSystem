package comAssignmentServlets;

import java.io.IOException;
import java.sql.*;
import java.util.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class EmployeeServlet extends HttpServlet {

    // Handle GET requests → show employee list
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<Map<String, Object>> employees = new ArrayList<>();

        try (Connection conn = DBUtil.getConnection()) {
            PreparedStatement ps = conn.prepareStatement(
                "SELECT id, Name_, department, salary, email, role_ FROM employees");
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Map<String, Object> emp = new HashMap<>();
                emp.put("id", rs.getInt("id"));
                emp.put("name", rs.getString("Name_"));
                emp.put("department", rs.getString("department"));
                emp.put("salary", rs.getDouble("salary"));
                emp.put("email", rs.getString("email"));
                emp.put("role", rs.getString("role_"));
                employees.add(emp);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        request.setAttribute("employeeList", employees);
        RequestDispatcher rd = request.getRequestDispatcher("admin.jsp");
        rd.forward(request, response);
    }

    // Handle POST requests → add/update/delete
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        try (Connection conn = DBUtil.getConnection()) {
            if ("add".equals(action)) {
                PreparedStatement ps = conn.prepareStatement(
                    "INSERT INTO employees(Name_, department, salary, email, role_, username, password_) VALUES(?,?,?,?,?,?,?)");
                ps.setString(1, request.getParameter("name"));
                ps.setString(2, request.getParameter("department"));
                ps.setDouble(3, Double.parseDouble(request.getParameter("salary")));
                ps.setString(4, request.getParameter("email"));
                ps.setString(5, request.getParameter("role"));
                ps.setString(6, request.getParameter("username"));
                ps.setString(7, request.getParameter("password"));
                ps.executeUpdate();

                // Redirect to EmailServlet
                response.sendRedirect("email?email=" + request.getParameter("email")
                    + "&name=" + request.getParameter("name"));
                return;
            }

            if ("update".equals(action)) {
                PreparedStatement ps = conn.prepareStatement(
                    "UPDATE employees SET Name_=?, department=?, salary=?, role_=?, username=?, password_=? WHERE email=?");
                ps.setString(1, request.getParameter("name"));
                ps.setString(2, request.getParameter("department"));
                ps.setDouble(3, Double.parseDouble(request.getParameter("salary")));
                ps.setString(4, request.getParameter("role"));
                ps.setString(5, request.getParameter("username"));
                ps.setString(6, request.getParameter("password"));
                ps.setString(7, request.getParameter("email"));
                ps.executeUpdate();

                // Redirect to EmailServlet
                response.sendRedirect("email?email=" + request.getParameter("email")
                    + "&name=" + request.getParameter("name"));
                return;
            }

            if ("delete".equals(action)) {
                PreparedStatement ps = conn.prepareStatement(
                    "DELETE FROM employees WHERE email=?");
                ps.setString(1, request.getParameter("email"));
                ps.executeUpdate();

                // Reload list
                response.sendRedirect("employee");
                return;
            }

            // Default reload
            response.sendRedirect("employee");

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("error.jsp");
        }
    }
}
