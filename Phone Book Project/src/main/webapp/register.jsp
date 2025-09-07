<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" import="java.util.*" import="com.conn.DbConnection"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Phone Book Application</title>
<link rel="stylesheet" href="component/style.css">
</head>
<body>
<%@include file="component/navbar.jsp" %>
<%
String sucssmsg=(String)session.getAttribute("sucssmsg");
String errormsg=(String)session.getAttribute("errormsg");
if(sucssmsg!=null) {
%>
<p> <%= sucssmsg %> </p>
<% 
session.removeAttribute("sucssmsg"); 
}
if(errormsg!=null) {
%>
<p> <%= errormsg %> </p>
<% session.removeAttribute("errormsg"); 
}
%>

<form action="RegisterServlet" method="post">
    <label>Enter Name</label><br>
    <input type="text" name="name" required><br><br>

    <label>Enter Email</label><br>
    <input type="email" name="email" required><br><br>

    <label>Enter Password</label><br>
    <input type="password" name="password" required><br><br>

    <div>
        <button type="submit">Register</button>
    </div>
</form>

<%@include file="component/footer.jsp" %>
</body>
</html>


