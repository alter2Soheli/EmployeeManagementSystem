<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<%@ page import="javax.servlet.http.HttpSession" %>
<!DOCTYPE html>
<html>
<head><title>Employee Profile</title></head>
<body>
    <h2>Welcome Employee</h2>
    <p>Hello, ${sessionScope.username}</p>
</body>
</html>
