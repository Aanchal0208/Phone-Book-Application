<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Phone Book Application</title>
</head>
<body>
<%@include file="component/navbar.jsp" %>
<%
String invalidmsg=(String)session.getAttribute("invalidmsg");
String logmsg=(String)session.getAttribute("logmsg");
if(invalidmsg!=null) {
%>
<p> <%= invalidmsg %> </p>
<% 
session.removeAttribute("sucssmsg"); 
}
if(logmsg!=null) {
%>
<p> <%= logmsg %> </p>
<% session.removeAttribute("errormsg"); 
}
%>

<form action="LoginServlet" method="post">
    <label>Email address</label><br>
    <input type="email" name="email"required><br><br>

    <label>Password</label><br>
    <input type="password" name="password" required><br><br>

    <div style="text-align:center;">
        <button type="submit">Login</button>
    </div>
</form>

<%@include file="component/footer.jsp" %>

</body>
</html>