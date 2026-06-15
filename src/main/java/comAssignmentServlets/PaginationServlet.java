package comAssignmentServlets;

import java.io.IOException;
import java.sql.*;
import java.util.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class PaginationServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int page = 1;
        int recordsPerPage = 5;

        // read and validate page
        String pageParam = request.getParameter("page");
        if (pageParam != null) {
            try { page = Math.max(1, Integer.parseInt(pageParam)); } catch (NumberFormatException ignored) {}
        }

        // read sort and direction, then map to DB column
        String sort = request.getParameter("sort");
        if (sort == null) sort = "id";

        String dir = request.getParameter("dir");
        if (dir == null) dir = "asc";
        dir = dir.equalsIgnoreCase("desc") ? "DESC" : "ASC";

        // map allowed sort keys to actual DB columns
        String sortColumn;
        switch (sort) {
            case "name": sortColumn = "Name_"; break;
            case "department": sortColumn = "department"; break;
            case "salary": sortColumn = "salary"; break;
            case "role": sortColumn = "role_"; break;
            default: sortColumn = "id"; break;
        }

        List<Map<String, Object>> employees = new ArrayList<>();
        int totalRecords = 0;

        try (Connection conn = DBUtil.getConnection()) {
            // get total count for disabling Next link
            try (PreparedStatement countPs = conn.prepareStatement("SELECT COUNT(*) FROM employees");
                 ResultSet countRs = countPs.executeQuery()) {
                if (countRs.next()) totalRecords = countRs.getInt(1);
            }

            // fetch page of results using LIMIT ? OFFSET ?
            String sql = "SELECT id, Name_, department, salary, email, role_ FROM employees "
                       + "ORDER BY " + sortColumn + " " + dir + " LIMIT ? OFFSET ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, recordsPerPage);
            ps.setInt(2, (page - 1) * recordsPerPage);

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Map<String, Object> emp = new HashMap<>();
                emp.put("id", rs.getInt("id"));
                emp.put("name", rs.getString("Name_"));    // map DB Name_ -> name
                emp.put("department", rs.getString("department"));
                emp.put("salary", rs.getDouble("salary"));
                emp.put("email", rs.getString("email"));
                emp.put("role", rs.getString("role_"));    // map DB role_ -> role
                employees.add(emp);
            }
            rs.close();
            ps.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        int totalPages = (int) Math.ceil(totalRecords / (double) recordsPerPage);

        request.setAttribute("employeeList", employees);
        request.setAttribute("currentPage", page);
        request.setAttribute("totalPages", totalPages);
        request.setAttribute("sort", sort);
        request.setAttribute("dir", dir.equals("DESC") ? "desc" : "asc");

        RequestDispatcher rd = request.getRequestDispatcher("admin.jsp");
        rd.forward(request, response);
    }
}
