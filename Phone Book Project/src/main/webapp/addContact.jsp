<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Phone Book Application</title>
<link rel="stylesheet" href="component/style.css">
</head>
<body>
<%@include file="component/navbar.jsp" %>
<%if(user==null)
	{
	String invalidmsg=(String)session.getAttribute("invalidmsg");
	response.sendRedirect("login.jsp");
	}
%>
<%
String sucssmsg = (String) session.getAttribute("sucssMsg");
String failedMsg = (String) session.getAttribute("failedMsg");
if (sucssmsg != null) {
%>
    <p style="color: green;"><%= sucssmsg %></p>
<%
    session.removeAttribute("sucssMsg");
}
if(failedMsg!=null) {
%>
<p style="color:red;"> <%= failedMsg %> </p>
<% session.removeAttribute("failedMsg"); 
}
%>

<form action="addContactServlet" method="post">
<h2 style="text-align:center;">Add Contact</h2>
<label>Name:</label>
<input name="name" type="text" required>

<label>Email:</label>
<input name="email" type="email" required>

<label>Phone Number:</label>
<input name="phoneno" type="text" required>

<label>About:</label>
<textarea name="about" rows="3" required></textarea>
<input type="submit" value="Submit">
</form>

<%@include file="component/footer.jsp" %>
</body>
</html>