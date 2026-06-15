<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Admin Dashboard</title>
</head>
<body>
    <h2>Admin Dashboard</h2>

    <!-- Add Employee Form -->
    <form action="employee" method="post">
        <input type="hidden" name="action" value="add"/>
        Name: <input type="text" name="name"/>
        Department: <input type="text" name="department"/>
        Salary: <input type="text" name="salary"/>
        Email: <input type="text" name="email"/>
        Role: <select name="role"><option>Employee</option><option>Admin</option></select>
        Username: <input type="text" name="username"/>
        Password: <input type="password" name="password"/>
        <input type="submit" value="Add Employee"/>
    </form>

    <h3>Employee List</h3>
    <table border="1">
    <tr>
        <th>ID</th>
        <th>
            <c:choose>
                <c:when test="${sort == 'name' && dir == 'asc'}">
                    <a href="pagination?sort=name&dir=desc&page=${currentPage}">Name ▲</a>
                </c:when>
                <c:when test="${sort == 'name' && dir == 'desc'}">
                    <a href="pagination?sort=name&dir=asc&page=${currentPage}">Name ▼</a>
                </c:when>
                <c:otherwise>
                    <a href="pagination?sort=name&dir=asc&page=${currentPage}">Name</a>
                </c:otherwise>
            </c:choose>
        </th>
        <th>
            <a href="pagination?sort=department&dir=${dir == 'asc' ? 'desc' : 'asc'}&page=${currentPage}">Department</a>
        </th>
        <th>
            <a href="pagination?sort=salary&dir=${dir == 'asc' ? 'desc' : 'asc'}&page=${currentPage}">Salary</a>
        </th>
        <th>Email</th>
        <th>
            <a href="pagination?sort=role&dir=${dir == 'asc' ? 'desc' : 'asc'}&page=${currentPage}">Role</a>
        </th>
        <th>Actions</th>
    </tr>
        <c:forEach var="emp" items="${employeeList}">
            <tr>
                <td>${emp.id}</td>
                <td>${emp.name}</td>
                <td>${emp.department}</td>
                <td>${emp.salary}</td>
                <td>${emp.email}</td>
                <td>${emp.role}</td>
                <td>
                    <!-- Update Form -->
                    <form action="employee" method="post" style="display:inline;">
                        <input type="hidden" name="action" value="update"/>
                        <input type="hidden" name="email" value="${emp.email}"/>
                        Name: <input type="text" name="name" value="${emp.name}"/>
                        Department: <input type="text" name="department" value="${emp.department}"/>
                        Salary: <input type="text" name="salary" value="${emp.salary}"/>
                        Role: <input type="text" name="role" value="${emp.role}"/>
                        Username: <input type="text" name="username"/>
                        Password: <input type="password" name="password"/>
                        <input type="submit" value="Update"/>
                    </form>

                    <!-- Delete Form -->
                    <form action="employee" method="post" style="display:inline;">
                        <input type="hidden" name="action" value="delete"/>
                        <input type="hidden" name="email" value="${emp.email}"/>
                        <input type="submit" value="Delete"/>
                    </form>
                </td>
            </tr>
        </c:forEach>
    </table>

    <!-- Pagination Links -->
    <div>
        <c:if test="${currentPage > 1}">
            <a href="pagination?page=${currentPage - 1}&sort=${param.sort}&dir=${param.dir}">Previous</a>
        </c:if>

        Page ${currentPage} of ${totalPages}

        <c:if test="${currentPage < totalPages}">
            <a href="pagination?page=${currentPage + 1}&sort=${param.sort}&dir=${param.dir}">Next</a>
        </c:if>
    </div>
</body>
</html>
