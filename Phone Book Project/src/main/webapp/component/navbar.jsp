<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="com.entity.User" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Phone Book Navigation</title>
<link rel="stylesheet" href="style.css">
</head>
<body>

<div class="navbar">
    <a class="logo" href="index.jsp">📞 Phone Book</a>
    <div class="nav-links">
        <a href="index.jsp">Home</a>
        <a href="addContact.jsp">Add Contact</a>
        <a href="viewContact.jsp">View</a>
    </div>
    <div class="user-section">
        <%
            User user = (User) session.getAttribute("user");
            if(user == null){
        %>
            <a href="login.jsp">Login</a>
            <a href="register.jsp">Register</a>
        <%
            } else {
        %>
            <span class="username">👤 <%= user.getName() %></span>
            <a class="logout" href="LogoutServlet">LogOut</a>
        <%
            }
        %>
    </div>
</div>

<!-- Example content -->

</body>
</html>
